package Steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import lombok.extern.slf4j.Slf4j;
import pages.LoginPage;
import utilities.DriverManager;

@Slf4j
public class LoginSteps {
    LoginPage loginPage = new LoginPage(DriverManager.getDriver());

    @Given("I put the username {string}")
    public void fillUserName(String string){
        loginPage.setUserNameTextBox(string);
    }

    @And("I put the password {string}")
    public void fillPass(String string){
        loginPage.setPasswordTextBox(string);
    }
    @Then("I click the login button")
    public void clickButton(){
        loginPage.clickLoginButton();
    }
}
