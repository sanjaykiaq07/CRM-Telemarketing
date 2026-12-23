
Feature: CRM Login Functionality

  @login
  Scenario Outline: Verify login with valid credentials
    Given User is on CRM login page
    And User enters the "<email>" in email field
    And User enters the "<password>" in password field
    When User clicks the Log In button
    Then User should navigate to the Dashboard with "<result>"

    Examples:
      | email             | password       | result  |
      | arun.kiaq@gmail.com | Arun@123 | success |


  @invalidlogin
  Scenario Outline: Verify login with invalid credentials
    Given User is on CRM logIn page
    And User enter the "<email>" in email field
    And User enter the "<password>" in password field
    When User click the Log In button
    Then User should remain on the login page with "<result>"

    Examples:
      | email                | password | result |
      | invalid@gmail.com    | wrong123 | fail   |
      | wronguser@gmail.com  | Arun@123 | fail   |
      | arun.kiaq@gmail.com  | wrong123 | fail   |
      | invalid@gmail.com    | Arun@123 | fail   |
      | arun                 | Arun@123 | fail   |
      |                      | Arun@123 | fail   |
