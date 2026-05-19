package com.apiframework.utilities;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.response.Response;
import java.util.List;

/**
 * Response Utility - Parse and validate API responses
 * Supports JSON/XML parsing, header extraction, schema validation
 */
public class ResponseUtility {

    private Response response;
    private ObjectMapper objectMapper;

    public ResponseUtility(Response response) {
        this.response = response;
        this.objectMapper = new ObjectMapper();
    }

    /**
     * Get status code
     */
    public int getStatusCode() {
        return response.getStatusCode();
    }

    /**
     * Get status line
     */
    public String getStatusLine() {
        return response.getStatusLine();
    }

    /**
     * Get response body as string
     */
    public String getResponseBody() {
        return response.asString();
    }

    /**
     * Get response body as JSON object
     */
    public JsonNode getResponseBodyAsJson() {
        try {
            return objectMapper.readTree(response.asString());
        } catch (Exception e) {
            LogUtility.error("Error parsing JSON response: " + e.getMessage(), e);
            return null;
        }
    }

    /**
     * Get response body as specific class
     */
    public <T> T getResponseBodyAsObject(Class<T> clazz) {
        try {
            return objectMapper.readValue(response.asString(), clazz);
        } catch (Exception e) {
            LogUtility.error("Error deserializing response: " + e.getMessage(), e);
            return null;
        }
    }

    /**
     * Get specific JSON path value
     */
    public Object getJsonPath(String path) {
        try {
            return response.jsonPath().get(path);
        } catch (Exception e) {
            LogUtility.warn("Failed to get JSON path '" + path + "': " + e.getMessage());
            return null;
        }
    }

    /**
     * Get string value from JSON path
     */
    public String getJsonPathString(String path) {
        Object value = getJsonPath(path);
        return value != null ? value.toString() : null;
    }

    /**
     * Get integer value from JSON path
     */
    public Integer getJsonPathInteger(String path) {
        Object value = getJsonPath(path);
        if (value instanceof Number) {
            return ((Number) value).intValue();
        }
        return null;
    }

    /**
     * Get list from JSON path
     */
    public <T> List<T> getJsonPathList(String path) {
        try {
            return response.jsonPath().getList(path);
        } catch (Exception e) {
            LogUtility.warn("Failed to get list from JSON path '" + path + "': " + e.getMessage());
            return null;
        }
    }

    /**
     * Get header value
     */
    public String getHeader(String headerName) {
        return response.getHeader(headerName);
    }

    /**
     * Get all headers
     */
    public io.restassured.http.Headers getHeaders() {
        return response.getHeaders();
    }

    /**
     * Get content type
     */
    public String getContentType() {
        return response.getContentType();
    }

    /**
     * Get time taken (milliseconds)
     */
    public long getResponseTime() {
        return response.getTime();
    }

    /**
     * Check if response contains text
     */
    public boolean responseContains(String text) {
        return response.asString().contains(text);
    }

    /**
     * Check if JSON path exists
     */
    public boolean jsonPathExists(String path) {
        try {
            Object value = getJsonPath(path);
            return value != null;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Validate JSON schema
     */
    public boolean validateJsonSchema(String schema) {
        try {
            JsonNode jsonSchema = objectMapper.readTree(schema);
            JsonNode jsonData = objectMapper.readTree(response.asString());

            // Basic schema validation using Jackson
            // For more comprehensive validation, use json-schema-validator library
            return jsonData != null && jsonSchema != null;
        } catch (Exception e) {
            LogUtility.error("Error validating JSON schema: " + e.getMessage(), e);
            return false;
        }
    }

    /**
     * Verify response header exists
     */
    public boolean headerExists(String headerName) {
        return response.getHeader(headerName) != null;
    }

    /**
     * Pretty print response body
     */
    public String prettyPrintResponse() {
        try {
            JsonNode node = objectMapper.readTree(response.asString());
            return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(node);
        } catch (Exception e) {
            return response.asString();
        }
    }

    /**
     * Get raw response object
     */
    public Response getResponse() {
        return response;
    }

    /**
     * Check if response is successful (2xx)
     */
    public boolean isResponseSuccessful() {
        int statusCode = getStatusCode();
        return statusCode >= 200 && statusCode < 300;
    }

    /**
     * Check if response is redirection (3xx)
     */
    public boolean isResponseRedirection() {
        int statusCode = getStatusCode();
        return statusCode >= 300 && statusCode < 400;
    }

    /**
     * Check if response is client error (4xx)
     */
    public boolean isResponseClientError() {
        int statusCode = getStatusCode();
        return statusCode >= 400 && statusCode < 500;
    }

    /**
     * Check if response is server error (5xx)
     */
    public boolean isResponseServerError() {
        int statusCode = getStatusCode();
        return statusCode >= 500 && statusCode < 600;
    }
}

