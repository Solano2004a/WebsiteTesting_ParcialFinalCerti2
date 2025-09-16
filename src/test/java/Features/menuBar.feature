Feature: The menu bar is visible everywhere
  Background: A user login to the SauceDemo app
    Given I am in the Sauce Demo website
    And I put the username "standard_user"
    And I put the password "secret_sauce"
    Then I click the login button
    Given The home page is displayed
    When I click the cart icon

#    @smoke
  Scenario Outline: The menu bar items are displayed on yourCart Page
    And I click the menu button on yourCart page
    Then The item "<item>" should be displayed on YourCart page
    Examples:
      | item            |
      | All Items       |
      | About           |
      | Logout          |
      | Reset App State |

      Scenario Outline: The menu bar items are displayed on Checkout Information Page
    When I click the checkout button on YourCart page
        And I click on the menu button on checkout page
    Then The item "<item>" should be displayed on Checkout page
    Examples:
      | item            |
      | All Items       |
      | About           |
      | Logout          |
      | Reset App State |

        Scenario Outline: The menu bar items are displayed on Overview Page
          When I click the checkout button on YourCart page
    Then I fill the checkout fields
      | name_example | lastName_example | 00000 |
    And I click the continue button on Checkout page
       And I click on the menu button on overview page
    Then The item "<item>" should be displayed on Overview page
    Examples:
      | item            |
      | All Items       |
      | About           |
      | Logout          |
      | Reset App State |