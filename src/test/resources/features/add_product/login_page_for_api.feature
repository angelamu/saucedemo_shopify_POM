Feature: Authentication API

  Scenario: User logs in successfully
    Given that the user wants to access the page
    And the user has valid credentials email "pruebamonarca01@gmail.com", and password "Shopify"
    When they send a POST request to the login endpoint
    Then they should receive a 200 status code
    And the response should contain a valid authentication token