Feature: Test Dummy API and Validate with Database

  Background:
    Given the Dummy API endpoint is ready
    And the database connection is established

  Scenario: Validate GET API response with status code and response body
    Given the API endpoint for getting post with id "1"
    When I send a GET request to the endpoint
    Then the response status code should be 200
    And the response should contain "userId"
    And the response should contain "title"

  Scenario: Validate API response contains expected fields
    Given the API endpoint for getting post with id "1"
    When I send a GET request to the endpoint
    Then the response status code should be 200
    And the JSON response should have field "userId"
    And the JSON response should have field "title"
    And the JSON response should have field "body"
    And the JSON response should have field "id"

  Scenario: Validate API response userId value
    Given the API endpoint for getting post with id "1"
    When I send a GET request to the endpoint
    Then the response status code should be 200
    And the JSON response field "userId" should have value "1"

  Scenario: Compare API response with database query result
    Given the API endpoint for getting post with id "1"
    When I send a GET request to the endpoint
    Then the response status code should be 200
    And I should query the database for post with id "1"
    And the API userId should match the database userId
    And the API title should match the database title

  Scenario: Validate response content type
    Given the API endpoint for getting post with id "1"
    When I send a GET request to the endpoint
    Then the response status code should be 200
    And the response content type should be "application/json"

  Scenario: Validate response time
    Given the API endpoint for getting post with id "1"
    When I send a GET request to the endpoint
    Then the response status code should be 200
    And the response time should be less than "5000" milliseconds

