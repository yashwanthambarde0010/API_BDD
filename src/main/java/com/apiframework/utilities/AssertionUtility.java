package com.apiframework.utilities;

import io.restassured.response.Response;
import java.util.Map;

/**
 * Assertion Utility - Reusable assertions for API testing
 * Provides fluent API for assertions with logging
 */
public class AssertionUtility {
    
    private ResponseUtility responseUtil;
    
    public AssertionUtility(Response response) {
        this.responseUtil = new ResponseUtility(response);
    }
    
    /**
     * Assert status code equals
     */
    public AssertionUtility assertStatusCode(int expectedStatus) {
        int actualStatus = responseUtil.getStatusCode();
        boolean passed = actualStatus == expectedStatus;
        LogUtility.logAssertion("Status Code: Expected " + expectedStatus + ", Actual " + actualStatus, passed);
        
        if (!passed) {
            throw new AssertionError("Expected status code " + expectedStatus + ", but got " + actualStatus);
        }
        return this;
    }
    
    /**
     * Assert status code is success (200-299)
     */
    public AssertionUtility assertStatusCodeIsSuccess() {
        boolean passed = responseUtil.isResponseSuccessful();
        LogUtility.logAssertion("Status Code is successful (2xx)", passed);
        
        if (!passed) {
            throw new AssertionError("Expected successful response (2xx), but got " + responseUtil.getStatusCode());
        }
        return this;
    }
    
    /**
     * Assert status code is not found (404)
     */
    public AssertionUtility assertStatusCodeNotFound() {
        return assertStatusCode(404);
    }
    
    /**
     * Assert status code is unauthorized (401)
     */
    public AssertionUtility assertStatusCodeUnauthorized() {
        return assertStatusCode(401);
    }
    
    /**
     * Assert status code is bad request (400)
     */
    public AssertionUtility assertStatusCodeBadRequest() {
        return assertStatusCode(400);
    }
    
    /**
     * Assert status code is created (201)
     */
    public AssertionUtility assertStatusCodeCreated() {
        return assertStatusCode(201);
    }
    
    /**
     * Assert response contains text
     */
    public AssertionUtility assertResponseContains(String text) {
        boolean passed = responseUtil.responseContains(text);
        LogUtility.logAssertion("Response contains '" + text + "'", passed);
        
        if (!passed) {
            throw new AssertionError("Response does not contain '" + text + "'");
        }
        return this;
    }
    
    /**
     * Assert response does not contain text
     */
    public AssertionUtility assertResponseNotContains(String text) {
        boolean passed = !responseUtil.responseContains(text);
        LogUtility.logAssertion("Response does not contain '" + text + "'", passed);
        
        if (!passed) {
            throw new AssertionError("Response contains '" + text + "', but should not");
        }
        return this;
    }
    
    /**
     * Assert JSON path exists
     */
    public AssertionUtility assertJsonPathExists(String path) {
        boolean passed = responseUtil.jsonPathExists(path);
        LogUtility.logAssertion("JSON path '" + path + "' exists", passed);
        
        if (!passed) {
            throw new AssertionError("JSON path '" + path + "' does not exist in response");
        }
        return this;
    }
    
    /**
     * Assert JSON path value equals
     */
    public AssertionUtility assertJsonPathValue(String path, Object expectedValue) {
        Object actualValue = responseUtil.getJsonPath(path);
        boolean passed = actualValue != null && actualValue.equals(expectedValue);
        LogUtility.logAssertion("JSON path '" + path + "': Expected " + expectedValue + ", Actual " + actualValue, passed);
        
        if (!passed) {
            throw new AssertionError("Expected value '" + expectedValue + "' at path '" + path + "', but got '" + actualValue + "'");
        }
        return this;
    }
    
    /**
     * Assert JSON path value not equals
     */
    public AssertionUtility assertJsonPathValueNotEquals(String path, Object unexpectedValue) {
        Object actualValue = responseUtil.getJsonPath(path);
        boolean passed = actualValue == null || !actualValue.equals(unexpectedValue);
        LogUtility.logAssertion("JSON path '" + path + "' value is not '" + unexpectedValue + "'", passed);
        
        if (!passed) {
            throw new AssertionError("Value at path '" + path + "' should not be '" + unexpectedValue + "'");
        }
        return this;
    }
    
    /**
     * Assert JSON path value contains text
     */
    public AssertionUtility assertJsonPathValueContains(String path, String text) {
        Object value = responseUtil.getJsonPath(path);
        boolean passed = value != null && value.toString().contains(text);
        LogUtility.logAssertion("JSON path '" + path + "' value contains '" + text + "'", passed);
        
        if (!passed) {
            throw new AssertionError("Value at path '" + path + "' does not contain '" + text + "'");
        }
        return this;
    }
    
    /**
     * Assert header exists
     */
    public AssertionUtility assertHeaderExists(String headerName) {
        boolean passed = responseUtil.headerExists(headerName);
        LogUtility.logAssertion("Header '" + headerName + "' exists", passed);
        
        if (!passed) {
            throw new AssertionError("Header '" + headerName + "' does not exist in response");
        }
        return this;
    }
    
    /**
     * Assert header value equals
     */
    public AssertionUtility assertHeaderValue(String headerName, String expectedValue) {
        String actualValue = responseUtil.getHeader(headerName);
        boolean passed = expectedValue.equals(actualValue);
        LogUtility.logAssertion("Header '" + headerName + "': Expected " + expectedValue + ", Actual " + actualValue, passed);
        
        if (!passed) {
            throw new AssertionError("Expected header value '" + expectedValue + "', but got '" + actualValue + "'");
        }
        return this;
    }
    
    /**
     * Assert response time is less than threshold
     */
    public AssertionUtility assertResponseTimeIsLessThan(long maxMilliseconds) {
        long responseTime = responseUtil.getResponseTime();
        boolean passed = responseTime < maxMilliseconds;
        LogUtility.logAssertion("Response time " + responseTime + "ms < " + maxMilliseconds + "ms", passed);
        
        if (!passed) {
            throw new AssertionError("Response time " + responseTime + "ms exceeds threshold " + maxMilliseconds + "ms");
        }
        return this;
    }
    
    /**
     * Assert response content type
     */
    public AssertionUtility assertContentType(String expectedContentType) {
        String actualContentType = responseUtil.getContentType();
        boolean passed = actualContentType != null && actualContentType.contains(expectedContentType);
        LogUtility.logAssertion("Content-Type: Expected to contain '" + expectedContentType + "', Actual '" + actualContentType + "'", passed);
        
        if (!passed) {
            throw new AssertionError("Expected content type containing '" + expectedContentType + "', but got '" + actualContentType + "'");
        }
        return this;
    }
    
    /**
     * Generic assertion for custom conditions
     */
    public AssertionUtility assertTrue(boolean condition, String message) {
        LogUtility.logAssertion(message, condition);
        
        if (!condition) {
            throw new AssertionError("Assertion failed: " + message);
        }
        return this;
    }
    
    /**
     * Generic assertion for false condition
     */
    public AssertionUtility assertFalse(boolean condition, String message) {
        return assertTrue(!condition, message);
    }
    
    /**
     * Get response utility for direct access
     */
    public ResponseUtility getResponseUtility() {
        return responseUtil;
    }
}

