@addProductShoppingCar
Feature: Add products to shopping car

  Scenario: add product to shopping car
    Given Juan wants to make a purchase
    When he add products to the shopping car
    Then he should see the products in the car

