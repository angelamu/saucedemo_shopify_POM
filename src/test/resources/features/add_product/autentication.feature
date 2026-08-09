Feature: User Registration and Identification

  @SignUp
  Scenario: User Registration and Identification
    Given the user navigates to the registration page
    When they complete the registration form with a valid first name, last name, email, and password
    Then they should be directed to the site's home page.