Feature: The checkout page is displayed
  Background: A user login to the SauceDemo app
    Given I am in the Sauce Demo website
    And I put the username "standard_user"
    And I put the password "secret_sauce"
    Then I click the login button

