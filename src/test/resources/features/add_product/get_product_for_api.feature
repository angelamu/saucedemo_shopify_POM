Feature: Get products for api

  Scenario: get products for api
    Given the SauceDemo store is available
    When I request  the list of products
    Then the response code should be 200
    And the list of products should not be empty
    And each product should contain a title and a price.