Feature: Authentication API

  Scenario: User logs in successfully
    Given the user has valid credentials
    When they send a POST request to the login endpoint
    Then they should receive a 200 status code
    And the response should contain a valid authentication token