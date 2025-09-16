Feature: The website is displayed
  Background: A user login to the SauceDemo app
    Given I am in the Sauce Demo website
    And I put the username "standard_user"
    And I put the password "secret_sauce"
    Then I click the login button


  Scenario Outline: Display all the Menu Items
    When The home page is displayed
    And I click the menu button
    Then The item "<item>" should be displayed
    Examples:
      | item            |
      | All Items       |
      | About           |
      | Logout          |
      | Reset App State |
#    Then The following menu items should be displayed
#      | All Items | About | Logout | Reset App State |

  Scenario: Display all the Product Prices
    Given The home page is displayed
    Then All the Product Prices are displayed




#  Scenario: Product images are displayed
#    Given The home page is displayed
#    Then All the product images are displayed
#    When I click the product name of "<product>", the product details should be displayed
#    And add to card button on screen should remain working
#  Examples:
#    | product                           |
#    | Sauce Labs Backpack               |
#    | Sauce Labs Bike Light             |
#    | Sauce Labs Bolt T-Shirt           |
#    | Sauce Labs Onesie                 |
#    | Sauce Labs Fleece Jacket          |
#    | Test.allTheThings() T-Shirt (Red) |

#  Scenario: sample
#    Given The home page is displayed
#    Then Show price label




