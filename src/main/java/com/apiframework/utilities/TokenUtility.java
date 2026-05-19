package com.apiframework.utilities;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

/**
 * Token Utility - Manages authentication tokens and API keys
 * Supports Bearer, API Key, Basic Auth, OAuth2, and JWT tokens
 */
public class TokenUtility {

    private static final Logger logger = LogManager.getLogger(TokenUtility.class);
    private static TokenUtility instance;
    private ConfigUtility config = ConfigUtility.getInstance();

    // Token cache
    private String currentToken;
    private LocalDateTime tokenExpiryTime;
    private String refreshToken;

    private TokenUtility() {
        // Private constructor for singleton
    }

    /**
     * Get singleton instance
     */
    public static synchronized TokenUtility getInstance() {
        if (instance == null) {
            instance = new TokenUtility();
        }
        return instance;
    }

    /**
     * Get authentication type from configuration
     */
    public String getAuthType() {
        return config.getAuthType();
    }

    /**
     * Get Bearer token with automatic refresh if needed
     */
    public String getBearerToken() {
        if (config.getAuthType().equalsIgnoreCase("bearer")) {
            String token = config.getBearerToken();
            if (token != null && !token.isEmpty()) {
                return token;
            }
        }

        // Check if token needs refresh
        if (isTokenExpired()) {
            refreshToken();
        }

        return currentToken;
    }

    /**
     * Get API key
     */
    public String getApiKey() {
        return config.getApiKey();
    }

    /**
     * Get Basic Authentication header value
     */
    public String getBasicAuthHeader() {
        String username = config.getAuthUsername();
        String password = config.getAuthPassword();

        if (username != null && password != null) {
            String credentials = username + ":" + password;
            return "Basic " + Base64.getEncoder().encodeToString(credentials.getBytes());
        }

        return null;
    }

    /**
     * Get Authorization header based on auth type
     */
    public String getAuthorizationHeader() {
        String authType = config.getAuthType().toLowerCase();

        switch (authType) {
            case "bearer":
                String token = getBearerToken();
                return token != null ? "Bearer " + token : null;

            case "basic":
                return getBasicAuthHeader();

            case "apikey":
                return getApiKey();

            case "oauth2":
                return getOAuth2Token();

            default:
                logger.warn("Unknown auth type: " + authType);
                return null;
        }
    }

    /**
     * Get OAuth2 token (placeholder for OAuth2 implementation)
     */
    private String getOAuth2Token() {
        // This would implement OAuth2 flow
        // For now, return configured bearer token
        return config.getBearerToken();
    }

    /**
     * Authenticate and get token from auth endpoint
     */
    public String authenticateAndGetToken() {
        try {
            String authType = config.getAuthType().toLowerCase();
            String tokenEndpoint = config.getTokenEndpoint();

            logger.info("Authenticating with type: " + authType);

            switch (authType) {
                case "oauth2":
                    return performOAuth2Authentication(tokenEndpoint);

                case "basic":
                    return performBasicAuthentication(tokenEndpoint);

                default:
                    // For other types, return configured token
                    return config.getBearerToken();
            }

        } catch (Exception e) {
            logger.error("Authentication failed: " + e.getMessage(), e);
            return null;
        }
    }

    /**
     * Perform OAuth2 authentication
     */
    private String performOAuth2Authentication(String endpoint) {
        Map<String, String> authData = new HashMap<>();
        authData.put("grant_type", config.getGrantType());
        authData.put("client_id", config.getClientId());
        authData.put("client_secret", config.getClientSecret());
        authData.put("username", config.getAuthUsername());
        authData.put("password", config.getAuthPassword());

        Response response = RestAssured.given()
                .contentType("application/x-www-form-urlencoded")
                .formParams(authData)
                .post(config.getBaseURL() + endpoint);

        if (response.getStatusCode() == 200) {
            String token = response.jsonPath().getString("access_token");
            String refreshToken = response.jsonPath().getString("refresh_token");
            int expiresIn = response.jsonPath().getInt("expires_in");

            // Cache token with expiry
            this.currentToken = token;
            this.refreshToken = refreshToken;
            this.tokenExpiryTime = LocalDateTime.now().plusSeconds(expiresIn);

            logger.info("OAuth2 authentication successful");
            return token;
        } else {
            logger.error("OAuth2 authentication failed: " + response.getStatusCode());
            return null;
        }
    }

    /**
     * Perform Basic authentication
     */
    private String performBasicAuthentication(String endpoint) {
        Map<String, String> authData = new HashMap<>();
        authData.put("username", config.getAuthUsername());
        authData.put("password", config.getAuthPassword());

        Response response = RestAssured.given()
                .contentType("application/json")
                .body(authData)
                .post(config.getBaseURL() + endpoint);

        if (response.getStatusCode() == 200) {
            String token = response.jsonPath().getString("token");
            this.currentToken = token;
            logger.info("Basic authentication successful");
            return token;
        } else {
            logger.error("Basic authentication failed: " + response.getStatusCode());
            return null;
        }
    }

    /**
     * Check if current token is expired
     */
    private boolean isTokenExpired() {
        if (tokenExpiryTime == null || currentToken == null) {
            return true;
        }

        // Check if token expires within buffer time
        LocalDateTime bufferTime = LocalDateTime.now().plusMinutes(config.getTokenRefreshBufferMinutes());
        return bufferTime.isAfter(tokenExpiryTime);
    }

    /**
     * Refresh token using refresh token
     */
    private void refreshToken() {
        if (refreshToken == null || !config.isTokenRefreshEnabled()) {
            logger.info("Token refresh not available or disabled");
            return;
        }

        try {
            Map<String, String> refreshData = new HashMap<>();
            refreshData.put("grant_type", "refresh_token");
            refreshData.put("refresh_token", refreshToken);
            refreshData.put("client_id", config.getClientId());
            refreshData.put("client_secret", config.getClientSecret());

            Response response = RestAssured.given()
                    .contentType("application/x-www-form-urlencoded")
                    .formParams(refreshData)
                    .post(config.getBaseURL() + config.getTokenEndpoint());

            if (response.getStatusCode() == 200) {
                String newToken = response.jsonPath().getString("access_token");
                String newRefreshToken = response.jsonPath().getString("refresh_token");
                int expiresIn = response.jsonPath().getInt("expires_in");

                this.currentToken = newToken;
                this.refreshToken = newRefreshToken;
                this.tokenExpiryTime = LocalDateTime.now().plusSeconds(expiresIn);

                logger.info("Token refreshed successfully");
            } else {
                logger.error("Token refresh failed: " + response.getStatusCode());
                // Clear tokens on refresh failure
                clearTokens();
            }

        } catch (Exception e) {
            logger.error("Token refresh error: " + e.getMessage(), e);
            clearTokens();
        }
    }

    /**
     * Clear cached tokens
     */
    public void clearTokens() {
        this.currentToken = null;
        this.refreshToken = null;
        this.tokenExpiryTime = null;
        logger.info("Tokens cleared");
    }

    /**
     * Validate JWT token (basic validation)
     */
    public boolean isValidJWTToken(String token) {
        if (token == null || token.isEmpty()) {
            return false;
        }

        try {
            // Basic JWT structure validation (header.payload.signature)
            String[] parts = token.split("\\.");
            return parts.length == 3;
        } catch (Exception e) {
            logger.error("JWT token validation error: " + e.getMessage());
            return false;
        }
    }

    /**
     * Get token expiry information
     */
    public String getTokenExpiryInfo() {
        if (tokenExpiryTime == null) {
            return "No token expiry information available";
        }

        return "Token expires at: " + tokenExpiryTime.toString();
    }
}
