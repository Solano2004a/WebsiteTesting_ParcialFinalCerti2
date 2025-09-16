Feature: The overview page is displayed
  Background: A user login to the SauceDemo app
    Given I am in the Sauce Demo website
    And I put the username "standard_user"
    And I put the password "secret_sauce"
    Then I click the login button
    Then The home page is displayed


  Scenario Outline: Product price match with product price showed on Overview page
    Given I add to the cart the product "<product>"
    Then I click the cart icon
    And I click the checkout button on YourCart page
    And I fill the checkout fields
      | name_example | lastName_example | 00000 |
    And I click the continue button on Checkout page
    Then The Item Total Price should match with "<product-price>"
    Examples:
#      | product                 |
#      | Sauce Labs Backpack     |
#      | Sauce Labs Bike Light   |
#      | Sauce Labs Bolt T-Shirt |
#      | Sauce Labs Onesie       |


      | product                           | product-price |
      | Sauce Labs Backpack               | 29.99         |
      | Sauce Labs Bike Light             | 9.99          |
      | Sauce Labs Bolt T-Shirt           | 15.99         |
      | Sauce Labs Onesie                 | 7.99          |
      | Sauce Labs Fleece Jacket          | 49.99         |
      | Test.allTheThings() T-Shirt (Red) | 15.99         |


