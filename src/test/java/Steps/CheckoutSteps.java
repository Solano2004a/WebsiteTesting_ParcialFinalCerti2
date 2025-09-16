package Steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import pages.CheckoutPage;
import utilities.DriverManager;

import java.util.List;

public class CheckoutSteps {
    CheckoutPage checkoutPage = new CheckoutPage(DriverManager.getDriver());

    @Then("I click on the menu button on checkout page")
    public void clickMenuBtn(){
        checkoutPage.clickMenubtn();
    }
    @Then("The item {string} should be displayed on Checkout page")
    public void displayMenuItems(String item) throws InterruptedException {

        Thread.sleep(100);
        Assertions.assertTrue(checkoutPage.ItemIsDisplayedOnMenuBar(item));
    }
    @Then("I fill the checkout fields")
    public void fillCheckoutInformation(DataTable checkoutInformation){
        List<String> data = checkoutInformation.transpose().asList(String.class);
        checkoutPage.fillNameField(data.get(0));
        checkoutPage.fillLastNameField(data.get(1));
        checkoutPage.fillZipCodeField(data.get(2));
    }

    @And("I click the continue button on Checkout page")
    public void clickContinueButton(){
        checkoutPage.clickButton();
    }
}
