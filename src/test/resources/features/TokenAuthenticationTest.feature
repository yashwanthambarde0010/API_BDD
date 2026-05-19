@api @authentication @token
Feature: API Authentication and Token Management
  As an API tester
  I want to test authentication mechanisms
  So that I can ensure secure API access

  Background:
    Given the Dummy API endpoint is ready

  @bearer @token
  Scenario: Validate Bearer token authentication
    Given the API endpoint for getting post with id "1"
    And I am authenticated with "bearer" authentication
    And I have a valid Bearer token
    When I send a GET request to the endpoint
    Then the response status code should be 200
    And the Authorization header should be present
    And the token should be valid

  @apikey @authentication
  Scenario: Validate API key authentication
    Given the API endpoint for getting post with id "1"
    And I am authenticated with "apikey" authentication
    And I have a valid API key
    When I send a GET request to the endpoint
    Then the response status code should be 200
    And the response should include valid authentication

  @basic @auth
  Scenario: Validate Basic authentication
    Given the API endpoint for getting post with id "1"
    And I am authenticated with "basic" authentication
    When I send a GET request to the endpoint
    Then the response status code should be 200
    And the Authorization header should be present

  @oauth2 @authentication
  Scenario: Validate OAuth2 authentication flow
    Given the API endpoint for getting post with id "1"
    And I am authenticated with "oauth2" authentication
    When I send a GET request to the endpoint
    Then the response status code should be 200
    And the response should include valid authentication

  @token @validation
  Scenario: Test token refresh and validation
    Given the API endpoint for getting post with id "1"
    And I am authenticated with "bearer" authentication
    And I have a valid Bearer token
    When I send a GET request to the endpoint
    Then the response status code should be 200
    And the token should be valid
    When I clear the authentication
    Then the Authorization header should be present
