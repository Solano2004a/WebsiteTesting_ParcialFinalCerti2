package Steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import pages.YourCartPage;
import utilities.DriverManager;

public class YourCartSteps {
    YourCartPage yourCartPage = new YourCartPage(DriverManager.getDriver());

    @And("I click the menu button on yourCart page")
    public void clickMenuButton() throws InterruptedException {
//        Thread.sleep(100);
        yourCartPage.clickMenuButton();
    }

    @Then("The item {string} should be displayed on YourCart page")
    public void displayMenuItems(String item) throws InterruptedException {

        Thread.sleep(100);
        Assertions.assertTrue(yourCartPage.ItemIsDisplayedOnMenuBar(item));
    }
    @And("I click the checkout button on YourCart page")
    public void clickChechoutButton(){
        yourCartPage.clickCheckoutButton();
    }

}
