package com.apiframework.utilities;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Log Utility - Centralized logging for API framework
 * Supports console and file logging
 */
public class LogUtility {

    private static final Logger logger = LogManager.getLogger(LogUtility.class);

    public static void info(String message) {
        logger.info(message);
    }

    public static void debug(String message) {
        logger.debug(message);
    }

    public static void warn(String message) {
        logger.warn(message);
    }

    public static void error(String message) {
        logger.error(message);
    }

    public static void error(String message, Throwable throwable) {
        logger.error(message, throwable);
    }

    public static void fatal(String message) {
        logger.fatal(message);
    }

    public static void trace(String message) {
        logger.trace(message);
    }

    /**
     * Log API Request details
     */
    public static void logAPIRequest(String method, String endpoint, Object body) {
        logger.info("========== API REQUEST ==========");
        logger.info("Method: " + method);
        logger.info("Endpoint: " + endpoint);
        if (body != null) {
            logger.info("Payload: " + body.toString());
        }
        logger.info("================================");
    }

    /**
     * Log API Response details
     */
    public static void logAPIResponse(int statusCode, Object body) {
        logger.info("========== API RESPONSE ==========");
        logger.info("Status Code: " + statusCode);
        if (body != null) {
            logger.info("Response: " + body.toString());
        }
        logger.info("==================================");
    }

    /**
     * Log Test step
     */
    public static void logTestStep(String stepName) {
        logger.info(">>> Step: " + stepName);
    }

    /**
     * Log assertion result
     */
    public static void logAssertion(String assertion, boolean result) {
        String status = result ? "✓ PASSED" : "✗ FAILED";
        logger.info("Assertion [" + status + "]: " + assertion);
    }
}

