Feature: User Registration and Identification

  @SignUp
  Scenario: User Registration and Identification
    Given the user navigates to the registration page
    When they complete the registration form with a valid first name "Angela", last name "Urrea", email "pruebamonarca01+3@gmail.com", and password "Shopify"
    Then they should be directed to the site's home page.