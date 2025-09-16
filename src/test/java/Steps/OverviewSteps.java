package Steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.junit.jupiter.api.Assertions;
import pages.OverviewPage;
import utilities.DriverManager;

public class OverviewSteps {
    OverviewPage overviewPage = new OverviewPage(DriverManager.getDriver());
    @And("I click on the menu button on overview page")
    public void clickMenuButton(){
        overviewPage.clickMenubTn();
    }


    @Then("The item {string} should be displayed on Overview page")
    public void displayMenuItems(String item) throws InterruptedException {

        Thread.sleep(100);
        Assertions.assertTrue(overviewPage.ItemIsDisplayedOnMenuBar(item));
    }


    @Then("The Item Total Price should match with {string}")
    public void matchProductPrice(String productPrice){
        overviewPage.productPriceMatch(productPrice);
    }
//    @Given("Show price label")
//    public void showSummaryTotalLabel(){
//        overviewPage.showSummaryTOtalLabel();
//    }
}
