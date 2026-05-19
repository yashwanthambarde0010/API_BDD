package com.apiframework.utilities;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import java.util.HashMap;
import java.util.Map;

/**
 * Request Utility - Build and send API requests
 * Supports GET, POST, PUT, DELETE with various options
 */
public class RequestUtility {

    private RequestSpecification requestSpec;
    private Map<String, String> headers;
    private String baseURL;

    public RequestUtility() {
        this.headers = new HashMap<>();
        this.baseURL = ConfigUtility.getInstance().getBaseURL();
        initialize();
    }

    /**
     * Initialize request specification
     */
    private void initialize() {
        requestSpec = RestAssured.given()
                .baseUri(baseURL)
                .contentType("application/json")
                .accept("application/json");

        addHeader("Content-Type", "application/json");
        addHeader("Accept", "application/json");

        // Add authentication header if configured
        addAuthenticationHeader();
    }

    /**
     * Add header to request
     */
    public RequestUtility addHeader(String key, String value) {
        headers.put(key, value);
        requestSpec.header(key, value);
        return this;
    }

    /**
     * Add multiple headers
     */
    public RequestUtility addHeaders(Map<String, String> headersMap) {
        headersMap.forEach(this::addHeader);
        return this;
    }

    /**
     * Add query parameter
     */
    public RequestUtility addQueryParam(String key, String value) {
        requestSpec.queryParam(key, value);
        return this;
    }

    /**
     * Add multiple query parameters
     */
    public RequestUtility addQueryParams(Map<String, String> params) {
        requestSpec.queryParams(params);
        return this;
    }

    /**
     * Add path parameter
     */
    public RequestUtility addPathParam(String key, String value) {
        requestSpec.pathParam(key, value);
        return this;
    }

    /**
     * Add path parameters
     */
    public RequestUtility addPathParams(Map<String, String> params) {
        requestSpec.pathParams(params);
        return this;
    }

    /**
     * Set request body (JSON)
     */
    public RequestUtility setBody(Object body) {
        requestSpec.body(body);
        return this;
    }

    /**
     * Set request body (JSON string)
     */
    public RequestUtility setBodyString(String body) {
        requestSpec.body(body);
        return this;
    }

    /**
     * Set base URL
     */
    public RequestUtility setBaseURL(String url) {
        this.baseURL = url;
        requestSpec.baseUri(url);
        return this;
    }

    /**
     * Set request timeout (milliseconds)
     */
    public RequestUtility setRequestTimeout(int timeout) {
        // RestAssured applies default timeout settings
        // Custom timeout can be set via system properties if needed
        return this;
    }

    /**
     * GET request
     */
    public Response get(String endpoint) {
        LogUtility.logAPIRequest("GET", baseURL + endpoint, null);
        Response response = requestSpec.get(endpoint);
        LogUtility.logAPIResponse(response.getStatusCode(), response.asString());
        return response;
    }

    /**
     * GET request with path parameters
     */
    public Response get(String endpoint, Map<String, String> pathParams) {
        addPathParams(pathParams);
        return get(endpoint);
    }

    /**
     * POST request
     */
    public Response post(String endpoint, Object body) {
        setBody(body);
        LogUtility.logAPIRequest("POST", baseURL + endpoint, body);
        Response response = requestSpec.post(endpoint);
        LogUtility.logAPIResponse(response.getStatusCode(), response.asString());
        return response;
    }

    /**
     * POST request with only endpoint
     */
    public Response post(String endpoint) {
        LogUtility.logAPIRequest("POST", baseURL + endpoint, null);
        Response response = requestSpec.post(endpoint);
        LogUtility.logAPIResponse(response.getStatusCode(), response.asString());
        return response;
    }

    /**
     * PUT request
     */
    public Response put(String endpoint, Object body) {
        setBody(body);
        LogUtility.logAPIRequest("PUT", baseURL + endpoint, body);
        Response response = requestSpec.put(endpoint);
        LogUtility.logAPIResponse(response.getStatusCode(), response.asString());
        return response;
    }

    /**
     * PUT request with path parameters
     */
    public Response put(String endpoint, Map<String, String> pathParams, Object body) {
        addPathParams(pathParams);
        return put(endpoint, body);
    }

    /**
     * DELETE request
     */
    public Response delete(String endpoint) {
        LogUtility.logAPIRequest("DELETE", baseURL + endpoint, null);
        Response response = requestSpec.delete(endpoint);
        LogUtility.logAPIResponse(response.getStatusCode(), response.asString());
        return response;
    }

    /**
     * DELETE request with path parameters
     */
    public Response delete(String endpoint, Map<String, String> pathParams) {
        addPathParams(pathParams);
        return delete(endpoint);
    }

    /**
     * PATCH request
     */
    public Response patch(String endpoint, Object body) {
        setBody(body);
        LogUtility.logAPIRequest("PATCH", baseURL + endpoint, body);
        Response response = requestSpec.patch(endpoint);
        LogUtility.logAPIResponse(response.getStatusCode(), response.asString());
        return response;
    }

    /**
     * Get request specification for advanced operations
     */
    public RequestSpecification getRequestSpec() {
        return requestSpec;
    }

    /**
     * Add authentication header based on configured auth type
     */
    public RequestUtility addAuthenticationHeader() {
        // Skip authentication for JSONPlaceholder (mock API)
        if (baseURL.contains("jsonplaceholder.typicode.com")) {
            LogUtility.info("Skipping authentication headers for JSONPlaceholder mock API");
            return this;
        }

        TokenUtility tokenUtil = TokenUtility.getInstance();
        String authHeader = tokenUtil.getAuthorizationHeader();

        if (authHeader != null) {
            String authType = ConfigUtility.getInstance().getAuthType().toLowerCase();

            switch (authType) {
                case "bearer":
                    addHeader("Authorization", authHeader);
                    break;

                case "basic":
                    addHeader("Authorization", authHeader);
                    break;

                case "apikey":
                    addHeader("X-API-Key", authHeader);
                    break;

                case "oauth2":
                    addHeader("Authorization", "Bearer " + authHeader);
                    break;

                default:
                    LogUtility.info("No authentication configured or unknown auth type: " + authType);
            }
        }

        return this;
    }

    /**
     * Update authentication header based on current token utility state
     */
    public RequestUtility updateAuthenticationHeader() {
        // Clear existing auth headers
        headers.remove("Authorization");
        headers.remove("X-API-Key");

        // Re-add authentication header
        addAuthenticationHeader();
        return this;
    }

    /**
     * Add custom authorization header
     */
    public RequestUtility addAuthorizationHeader(String tokenType, String token) {
        String headerValue = tokenType + " " + token;
        addHeader("Authorization", headerValue);
        return this;
    }

    /**
     * Add Bearer token header
     */
    public RequestUtility addBearerToken(String token) {
        addHeader("Authorization", "Bearer " + token);
        return this;
    }

    /**
     * Add API key header
     */
    public RequestUtility addApiKeyHeader(String apiKey) {
        addHeader("X-API-Key", apiKey);
        return this;
    }

    /**
     * Add custom token header
     */
    public RequestUtility addTokenHeader(String headerName, String token) {
        addHeader(headerName, token);
        return this;
    }

    /**
     * Authenticate and update token
     */
    public RequestUtility authenticate() {
        TokenUtility tokenUtil = TokenUtility.getInstance();
        String token = tokenUtil.authenticateAndGetToken();

        if (token != null) {
            addBearerToken(token);
        }

        return this;
    }

    /**
     * Clear authentication headers
     */
    public RequestUtility clearAuthentication() {
        headers.remove("Authorization");
        headers.remove("X-API-Key");
        // Reinitialize to reset headers
        initialize();
        return this;
    }

    /**
     * Reset request utility for new request
     */
    public void reset() {
        initialize();
    }
}
