package com.apiframework.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Configuration Utility - Loads and manages configuration properties
 * Supports multiple environments (dev, QA, prod)
 */
public class ConfigUtility {
    
    private static final Logger logger = LogManager.getLogger(ConfigUtility.class);
    private static Properties properties = new Properties();
    private static ConfigUtility instance;
    
    private ConfigUtility() {
        loadProperties();
    }
    
    /**
     * Get singleton instance of ConfigUtility
     */
    public static synchronized ConfigUtility getInstance() {
        if (instance == null) {
            instance = new ConfigUtility();
        }
        return instance;
    }
    
    /**
     * Load properties from config.properties file
     */
    private void loadProperties() {
        try {
            String environment = System.getProperty("env", "qa");
            String configFile = "config_" + environment + ".properties";

            // Load from classpath
            try (FileInputStream fis = new FileInputStream("src/main/resources/" + configFile)) {
                properties.load(fis);
            } catch (IOException e1) {
                // Try loading from target/classes
                try (FileInputStream fis = new FileInputStream("target/classes/" + configFile)) {
                    properties.load(fis);
                }
            }

            logger.info("Configuration loaded successfully for environment: " + environment);
        } catch (IOException e) {
            logger.error("Failed to load configuration properties: " + e.getMessage());
            throw new RuntimeException("Failed to load config properties", e);
        }
    }
    
    /**
     * Get property value by key
     */
    public String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            logger.warn("Property not found: " + key);
        }
        return value;
    }
    
    /**
     * Get property value with default
     */
    public String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }
    
    /**
     * Get API base URL
     */
    public String getBaseURL() {
        return getProperty("api.base.url");
    }
    
    /**
     * Get API timeout (seconds)
     */
    public int getTimeout() {
        return Integer.parseInt(getProperty("api.timeout", "30"));
    }
    
    /**
     * Get retry count
     */
    public int getRetryCount() {
        return Integer.parseInt(getProperty("api.retry.count", "3"));
    }
    
    /**
     * Database Configuration Methods
     */
    public String getDBHost() {
        return getProperty("db.host");
    }
    
    public String getDBPort() {
        return getProperty("db.port");
    }
    
    public String getDBName() {
        return getProperty("db.name");
    }
    
    public String getDBUser() {
        return getProperty("db.user");
    }
    
    public String getDBPassword() {
        return getProperty("db.password");
    }
    
    public String getDBDriver() {
        return getProperty("db.driver");
    }
    
    public String getDBType() {
        return getProperty("db.type", "mysql");
    }
    
    /**
     * Report Configuration
     */
    public String getReportPath() {
        return getProperty("report.path", "target/reports");
    }
    
    public boolean isExtentReportEnabled() {
        return Boolean.parseBoolean(getProperty("report.extent.enabled", "true"));
    }
    
    public boolean isAllureReportEnabled() {
        return Boolean.parseBoolean(getProperty("report.allure.enabled", "true"));
    }
    
    /**
     * Logging Configuration
     */
    public String getLogLevel() {
        return getProperty("log.level", "INFO");
    }
    
    /**
     * Get environment type
     */
    public String getEnvironment() {
        return System.getProperty("env", "dev");
    }
    
    /**
     * Authentication/Token Configuration Methods
     */
    public String getAuthType() {
        return getProperty("auth.type", "bearer");
    }
    
    public String getBearerToken() {
        return getProperty("auth.bearer.token");
    }
    
    public String getApiKey() {
        return getProperty("auth.api.key");
    }
    
    public String getAuthUsername() {
        return getProperty("auth.username");
    }
    
    public String getAuthPassword() {
        return getProperty("auth.password");
    }
    
    public String getClientId() {
        return getProperty("auth.client.id");
    }
    
    public String getClientSecret() {
        return getProperty("auth.client.secret");
    }
    
    public String getGrantType() {
        return getProperty("auth.grant.type", "password");
    }
    
    public String getTokenEndpoint() {
        return getProperty("auth.token.endpoint", "/auth/login");
    }
    
    public boolean isTokenRefreshEnabled() {
        return Boolean.parseBoolean(getProperty("auth.token.refresh.enabled", "true"));
    }
    
    public int getTokenRefreshBufferMinutes() {
        return Integer.parseInt(getProperty("auth.token.refresh.buffer.minutes", "5"));
    }
}
