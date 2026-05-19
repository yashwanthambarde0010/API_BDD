package com.apiframework.client;

import com.apiframework.utilities.AssertionUtility;
import com.apiframework.utilities.ConfigUtility;
import com.apiframework.utilities.LogUtility;
import com.apiframework.utilities.RequestUtility;
import com.apiframework.utilities.ResponseUtility;
import io.restassured.response.Response;

/**
 * Base API Client - Reusable API methods
 * Extends RequestUtility for common API operations
 */
public class ApiClient {

    protected RequestUtility requestUtil;
    protected ResponseUtility responseUtil;
    protected AssertionUtility assertionUtil;

    public ApiClient() {
        this.requestUtil = new RequestUtility();
    }

    /**
     * Execute GET request
     */
    public Response executeGet(String endpoint) {
        LogUtility.info("Executing GET: " + endpoint);
        Response response = requestUtil.get(endpoint);
        this.responseUtil = new ResponseUtility(response);
        this.assertionUtil = new AssertionUtility(response);
        return response;
    }

    /**
     * Execute POST request
     */
    public Response executePost(String endpoint, Object body) {
        LogUtility.info("Executing POST: " + endpoint);
        Response response = requestUtil.post(endpoint, body);
        this.responseUtil = new ResponseUtility(response);
        this.assertionUtil = new AssertionUtility(response);
        return response;
    }

    /**
     * Execute PUT request
     */
    public Response executePut(String endpoint, Object body) {
        LogUtility.info("Executing PUT: " + endpoint);
        Response response = requestUtil.put(endpoint, body);
        this.responseUtil = new ResponseUtility(response);
        this.assertionUtil = new AssertionUtility(response);
        return response;
    }

    /**
     * Execute DELETE request
     */
    public Response executeDelete(String endpoint) {
        LogUtility.info("Executing DELETE: " + endpoint);
        Response response = requestUtil.delete(endpoint);
        this.responseUtil = new ResponseUtility(response);
        this.assertionUtil = new AssertionUtility(response);
        return response;
    }

    /**
     * Execute PATCH request
     */
    public Response executePatch(String endpoint, Object body) {
        LogUtility.info("Executing PATCH: " + endpoint);
        Response response = requestUtil.patch(endpoint, body);
        this.responseUtil = new ResponseUtility(response);
        this.assertionUtil = new AssertionUtility(response);
        return response;
    }

    /**
     * Get response utility
     */
    public ResponseUtility getResponseUtil() {
        return responseUtil;
    }

    /**
     * Get assertion utility
     */
    public AssertionUtility getAssertionUtil() {
        return assertionUtil;
    }

    /**
     * Get request utility
     */
    public RequestUtility getRequestUtil() {
        return requestUtil;
    }

    /**
     * Get last response status code
     */
    public int getLastResponseStatusCode() {
        return responseUtil != null ? responseUtil.getStatusCode() : -1;
    }

    /**
     * Get last response body
     */
    public String getLastResponseBody() {
        return responseUtil != null ? responseUtil.getResponseBody() : null;
    }
}

