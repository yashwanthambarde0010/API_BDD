Feature: Data-Driven API Tests

  @api @regression @datadriven
  Scenario Outline: Validate GET API with different post IDs
    Given the API endpoint for getting post with id "<postId>"
    When I send a GET request to the endpoint
    Then the response status code should be 200
    And the JSON response should have field "userId"
    And the JSON response field "id" should have value "<postId>"

    Examples: Post IDs
      | postId |
      | 1      |
      | 2      |
      | 3      |
      | 4      |
      | 5      |

  @api @regression @validation
  Scenario Outline: Validate multiple response fields
    Given the API endpoint for getting post with id "<postId>"
    When I send a GET request to the endpoint
    Then the response status code should be 200
    And the JSON response field "userId" should have value "<userId>"
    And the response should contain "<expectedText>"

    Examples: Validation Data
      | postId | userId | expectedText                              |
      | 1      | 1      | sunt aut facere repellat provident       |
      | 2      | 1      | qui est esse                             |
      | 3      | 1      | et iusto sed quo iure                    |
