package com.apiframework.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.qameta.allure.Allure;
import java.io.IOException;
import java.nio.file.Paths;

/**
 * Report Utility - Generate ExtentReports and Allure reports
 * Integrates with test execution for professional reporting
 */
public class ReportUtility {

    private static ExtentReports extentReports;
    private static ExtentTest extentTest;
    private static final String EXTENT_REPORT_PATH = "target/reports/extent-reports.html";

    /**
     * Initialize Extent Reports
     */
    public static void initializeExtentReports() {
        if (extentReports == null) {
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(EXTENT_REPORT_PATH);
            sparkReporter.config().setReportName("API Test Automation Report");
            sparkReporter.config().setDocumentTitle("API Test Report");
            sparkReporter.config().setTheme(com.aventstack.extentreports.reporter.configuration.Theme.DARK);

            extentReports = new ExtentReports();
            extentReports.attachReporter(sparkReporter);

            // Add system information
            extentReports.setSystemInfo("Environment", ConfigUtility.getInstance().getEnvironment());
            extentReports.setSystemInfo("OS", System.getProperty("os.name"));
            extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));

            LogUtility.info("Extent Reports initialized: " + EXTENT_REPORT_PATH);
        }
    }

    /**
     * Create test in Extent Reports
     */
    public static void startTest(String testName, String description) {
        initializeExtentReports();
        extentTest = extentReports.createTest(testName, description);
        LogUtility.info("Test started in report: " + testName);
    }

    /**
     * Log info in Extent Reports
     */
    public static void logInfo(String message) {
        if (extentTest != null) {
            extentTest.info(message);
        }
        LogUtility.info(message);
    }

    /**
     * Log pass in Extent Reports
     */
    public static void logPass(String message) {
        if (extentTest != null) {
            extentTest.pass(message);
        }
        LogUtility.info(message);
    }

    /**
     * Log fail in Extent Reports
     */
    public static void logFail(String message) {
        if (extentTest != null) {
            extentTest.fail(message);
        }
        LogUtility.error(message);
    }

    /**
     * Log fail with exception in Extent Reports
     */
    public static void logFailWithException(String message, Throwable exception) {
        if (extentTest != null) {
            extentTest.fail(exception);
        }
        LogUtility.error(message, exception);
    }

    /**
     * Log warning in Extent Reports
     */
    public static void logWarning(String message) {
        if (extentTest != null) {
            extentTest.warning(message);
        }
        LogUtility.warn(message);
    }

    /**
     * Log skip in Extent Reports
     */
    public static void logSkip(String message) {
        if (extentTest != null) {
            extentTest.skip(message);
        }
        LogUtility.warn(message);
    }

    /**
     * Log API request/response
     */
    public static void logAPIDetails(String method, String endpoint, int statusCode, String response) {
        String details = "Method: " + method + "\nEndpoint: " + endpoint + "\nStatus: " + statusCode;

        if (extentTest != null) {
            extentTest.info(details);
            extentTest.info("Response: \n" + response);
        }

        LogUtility.info(details);
    }

    /**
     * Flush and close Extent Reports
     */
    public static void flushExtentReports() {
        if (extentReports != null) {
            extentReports.flush();
            LogUtility.info("Extent Reports flushed and closed");
        }
    }

    /**
     * Log to Allure Report
     */
    public static void logToAllure(String message) {
        Allure.step(message);
    }

    /**
     * Log API call to Allure
     */
    public static void logAPIToAllure(String method, String endpoint, int statusCode) {
        String stepName = method + " " + endpoint + " - Status: " + statusCode;
        Allure.step(stepName);
    }

    /**
     * Add attachment to Allure Report (screenshot, logs, etc.)
     */
    public static void addAttachmentToAllure(String name, String mimeType, String content) {
        Allure.addAttachment(name, mimeType, content, ".jpg");
    }

    /**
     * Generate report directory if not exists
     */
    public static void ensureReportDirectory() {
        String reportPath = ConfigUtility.getInstance().getReportPath();
        FileUtility.createDirectoryIfNotExists(reportPath);
    }

    /**
     * Get current extent test
     */
    public static ExtentTest getCurrentTest() {
        return extentTest;
    }

    /**
     * Get extent reports instance
     */
    public static ExtentReports getExtentReports() {
        return extentReports;
    }
}

