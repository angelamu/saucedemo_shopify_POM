@addProductShoppingCar
Feature: Add products to shopping car

  Scenario: add product to shopping car
    Given Juan wants to make a purchase
    When he authenticates on the page using a email "pruebamanarca01@gmail.com", and password "Shopify"
    And he add products to the shopping car
    And he fills out the delivery form in checkout pais "Colombia", first name "Angela", last name "Urrea", company "Shopify", address "carrera 28 # 31-51", ciudad "Medellin", provincia "Antioquia"
    Then he should see the products in the car "Striped top", "Grey jacket"

