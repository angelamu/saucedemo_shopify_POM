@addProductShoppingCar
Feature: Add products to shopping car

  Scenario: add product to shopping car
    Given Juan wants to make a purchase
    When he authenticates on the page using a email "pruebamanarca01@gmail.com", and password "Shopify"
    And he add products to the shopping car
    Then he should see the products in the car

