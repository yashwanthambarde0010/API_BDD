package com.apiframework.hooks;

import com.apiframework.utilities.DatabaseUtility;
import com.apiframework.utilities.LogUtility;
import com.apiframework.utilities.ReportUtility;
import io.cucumber.java.Before;
import io.cucumber.java.After;

/**
 * Cucumber Hooks - Setup and Teardown for test execution
 */
public class Hooks {

    /**
     * Setup - Run before each scenario
     */
    @Before
    public void setUp() {
        LogUtility.info("========== Scenario Setup Started ==========");

        // Initialize reporting
        ReportUtility.ensureReportDirectory();
        ReportUtility.initializeExtentReports();

        // Initialize database
        try {
            DatabaseUtility.getInstance().testConnection();
            LogUtility.info("Database connection verified");
        } catch (Exception e) {
            LogUtility.warn("Database initialization skipped: " + e.getMessage());
        }
    }

    /**
     * Teardown - Run after each scenario
     */
    @After
    public void tearDown() {
        LogUtility.info("========== Scenario Teardown Started ==========");

        // Close database connections
        try {
            DatabaseUtility.getInstance().closeConnectionPool();
            LogUtility.info("Database connection pool closed");
        } catch (Exception e) {
            LogUtility.warn("Database cleanup failed: " + e.getMessage());
        }

        LogUtility.info("========== Scenario Execution Completed ==========\n");
    }

    /**
     * Cleanup on test failure
     */
    @After(value = "{failed}")
    public void failureCleanup() {
        LogUtility.error("========== Test Failed ==========");
        ReportUtility.logFail("Scenario failed - Check logs for details");
    }
}

