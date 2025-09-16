package Steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import pages.HomePage;
import utilities.DriverManager;

import java.util.List;

public class HomeSteps {
    HomePage homePage = new HomePage(DriverManager.getDriver());

    @Then("The home page is displayed")
    public void verifyTitle() throws InterruptedException {
        Assertions.assertTrue(homePage.verifyThatLogoIsDisplayed());
    }

    @And("I click the menu button")
    public void clickMenuBtn(){
        homePage.clickMenuButton();
    }


    @Then("The item {string} should be displayed")
    public void displayMenuItems(String item) throws InterruptedException {

        Thread.sleep(200);
        Assertions.assertTrue(homePage.ItemsDisplayedOnMenuBar(item));
    }

    @Then("All the Product Prices are displayed")
    public void displayProductPrices(){
        Assertions.assertTrue(homePage.productHasPriceDisplayed());
    }

    @Given("I add to the cart the product {string}")
    public void addProductToCard(String product){
        homePage.addProductToCart(product);
    }
    @When("I click the cart icon")
    public void clickCartIconButton(){
        homePage.clickCartIcon();
    }



    @Then("All the product images are displayed")
    public void showAllImages(){
//        homePage.getProductImages();
        Assertions.assertFalse(!homePage.productImgAreDisplayed());
    }

//    @When("I click the product name of {string}, the product details should be displayed")
//    public void displayProductDetails(String prodName){
//        homePage.clickProductName(prodName);
//        Assertions.assertTrue(homePage.productDetailsIsDisplayed());
//    }
//    @Then("Show price label")
//    public void displayProductPrice(){
//        Assertions.assertTrue(homePage.productHasPriceDisplayed());
//        System.out.println(homePage.showSummaryTOtalLabel());
//    }



}
