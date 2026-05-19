package com.apiframework.utilities;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Database Utility - Connect to database and execute queries
 * Supports MySQL, PostgreSQL, Oracle with parameterized queries
 * Uses HikariCP for connection pooling
 */
public class DatabaseUtility {

    private static HikariDataSource dataSource;
    private static DatabaseUtility instance;

    private DatabaseUtility() {
        initialize();
    }

    /**
     * Get singleton instance
     */
    public static synchronized DatabaseUtility getInstance() {
        if (instance == null) {
            instance = new DatabaseUtility();
        }
        return instance;
    }

    /**
     * Initialize database connection pool
     */
    private void initialize() {
        try {
            ConfigUtility config = ConfigUtility.getInstance();
            String dbType = config.getDBType();
            String host = config.getDBHost();
            String port = config.getDBPort();
            String dbName = config.getDBName();
            String user = config.getDBUser();
            String password = config.getDBPassword();

            String connectionUrl = buildConnectionUrl(dbType, host, port, dbName);

            HikariConfig hikariConfig = new HikariConfig();
            hikariConfig.setJdbcUrl(connectionUrl);
            hikariConfig.setUsername(user);
            hikariConfig.setPassword(password);
            hikariConfig.setMaximumPoolSize(10);
            hikariConfig.setMinimumIdle(5);
            hikariConfig.setConnectionTimeout(30000);
            hikariConfig.setIdleTimeout(600000);
            hikariConfig.setMaxLifetime(1800000);

            dataSource = new HikariDataSource(hikariConfig);
            LogUtility.info("Database connection pool initialized successfully");
        } catch (Exception e) {
            LogUtility.error("Failed to initialize database connection: " + e.getMessage(), e);
            throw new RuntimeException("Database initialization failed", e);
        }
    }

    /**
     * Build connection URL based on database type
     */
    private String buildConnectionUrl(String dbType, String host, String port, String dbName) {
        switch (dbType.toLowerCase()) {
            case "mysql":
                return "jdbc:mysql://" + host + ":" + port + "/" + dbName + "?useSSL=false&allowPublicKeyRetrieval=true";
            case "postgres":
            case "postgresql":
                return "jdbc:postgresql://" + host + ":" + port + "/" + dbName;
            case "oracle":
                return "jdbc:oracle:thin:@" + host + ":" + port + ":" + dbName;
            default:
                throw new IllegalArgumentException("Unsupported database type: " + dbType);
        }
    }

    /**
     * Get database connection from pool
     */
    private Connection getConnection() throws SQLException {
        if (dataSource == null) {
            throw new RuntimeException("Database connection pool not initialized");
        }
        return dataSource.getConnection();
    }

    /**
     * Execute SELECT query and return list of maps (each map represents a row)
     */
    public List<Map<String, Object>> executeQuery(String query, Object... params) {
        List<Map<String, Object>> results = new ArrayList<>();

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            // Set parameters
            for (int i = 0; i < params.length; i++) {
                stmt.setObject(i + 1, params[i]);
            }

            LogUtility.info("Executing query: " + query);
            try (ResultSet rs = stmt.executeQuery()) {
                int columnCount = rs.getMetaData().getColumnCount();

                while (rs.next()) {
                    Map<String, Object> row = new HashMap<>();
                    for (int i = 1; i <= columnCount; i++) {
                        String columnName = rs.getMetaData().getColumnName(i);
                        Object value = rs.getObject(i);
                        row.put(columnName, value);
                    }
                    results.add(row);
                }
            }

            LogUtility.info("Query executed successfully. Rows returned: " + results.size());
        } catch (SQLException e) {
            LogUtility.error("Database query execution failed: " + e.getMessage(), e);
            throw new RuntimeException("Query execution failed", e);
        }

        return results;
    }

    /**
     * Execute query and return single value
     */
    public Object executeSingleValueQuery(String query, Object... params) {
        List<Map<String, Object>> results = executeQuery(query, params);

        if (results.isEmpty()) {
            return null;
        }

        Map<String, Object> firstRow = results.get(0);
        return firstRow.values().iterator().next();
    }

    /**
     * Execute query and return single row
     */
    public Map<String, Object> executeSingleRowQuery(String query, Object... params) {
        List<Map<String, Object>> results = executeQuery(query, params);
        return results.isEmpty() ? null : results.get(0);
    }

    /**
     * Execute UPDATE query
     */
    public int executeUpdate(String query, Object... params) {
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            // Set parameters
            for (int i = 0; i < params.length; i++) {
                stmt.setObject(i + 1, params[i]);
            }

            LogUtility.info("Executing update: " + query);
            int rowsAffected = stmt.executeUpdate();
            LogUtility.info("Update executed successfully. Rows affected: " + rowsAffected);

            return rowsAffected;
        } catch (SQLException e) {
            LogUtility.error("Database update execution failed: " + e.getMessage(), e);
            throw new RuntimeException("Update execution failed", e);
        }
    }

    /**
     * Execute DELETE query
     */
    public int executeDelete(String query, Object... params) {
        return executeUpdate(query, params);
    }

    /**
     * Execute INSERT query
     */
    public int executeInsert(String query, Object... params) {
        return executeUpdate(query, params);
    }

    /**
     * Check if table exists
     */
    public boolean tableExists(String tableName) {
        try (Connection conn = getConnection()) {
            DatabaseMetaData metaData = conn.getMetaData();
            try (ResultSet rs = metaData.getTables(null, null, tableName, new String[]{"TABLE"})) {
                return rs.next();
            }
        } catch (SQLException e) {
            LogUtility.error("Failed to check table existence: " + e.getMessage(), e);
            return false;
        }
    }

    /**
     * Get column names of a table
     */
    public List<String> getColumnNames(String tableName) {
        List<String> columnNames = new ArrayList<>();

        try (Connection conn = getConnection()) {
            DatabaseMetaData metaData = conn.getMetaData();
            try (ResultSet rs = metaData.getColumns(null, null, tableName, null)) {
                while (rs.next()) {
                    columnNames.add(rs.getString("COLUMN_NAME"));
                }
            }
        } catch (SQLException e) {
            LogUtility.error("Failed to get column names: " + e.getMessage(), e);
        }

        return columnNames;
    }

    /**
     * Execute raw SQL query
     */
    public void executeRawSQL(String sql) {
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            LogUtility.info("Executing raw SQL: " + sql);
            stmt.execute();
            LogUtility.info("Raw SQL executed successfully");
        } catch (SQLException e) {
            LogUtility.error("Raw SQL execution failed: " + e.getMessage(), e);
            throw new RuntimeException("Raw SQL execution failed", e);
        }
    }

    /**
     * Test database connection
     */
    public boolean testConnection() {
        try (Connection conn = getConnection()) {
            boolean isValid = conn.isValid(5);
            if (isValid) {
                LogUtility.info("Database connection test successful");
            }
            return isValid;
        } catch (SQLException e) {
            LogUtility.error("Database connection test failed: " + e.getMessage(), e);
            return false;
        }
    }

    /**
     * Close connection pool
     */
    public void closeConnectionPool() {
        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
            LogUtility.info("Database connection pool closed");
        }
    }

    /**
     * Get count of rows in table
     */
    public long getRowCount(String tableName) {
        Object count = executeSingleValueQuery("SELECT COUNT(*) FROM " + tableName);
        return count != null ? ((Number) count).longValue() : 0;
    }

    /**
     * Truncate table (DELETE all rows)
     */
    public void truncateTable(String tableName) {
        executeUpdate("DELETE FROM " + tableName);
        LogUtility.info("Table '" + tableName + "' truncated (all rows deleted)");
    }

    /**
     * Compare API response with database query result
     */
    public boolean compareResponseWithDB(String dbQuery, Object dbQueryValue, String apiResponseValue, boolean caseSensitive) {
        try {
            String dbValue = String.valueOf(dbQueryValue);
            String apiValue = String.valueOf(apiResponseValue);

            if (!caseSensitive) {
                dbValue = dbValue.toLowerCase();
                apiValue = apiValue.toLowerCase();
            }

            boolean matches = dbValue.equals(apiValue);
            String result = matches ? "MATCHED" : "NOT MATCHED";
            LogUtility.info("DB value: " + dbValue + " | API value: " + apiValue + " | Result: " + result);

            return matches;
        } catch (Exception e) {
            LogUtility.error("Error comparing DB and API response: " + e.getMessage(), e);
            return false;
        }
    }
}

