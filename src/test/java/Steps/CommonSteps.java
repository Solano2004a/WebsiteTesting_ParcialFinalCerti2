package Steps;

import io.cucumber.java.en.Given;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import utilities.DriverManager;

public class CommonSteps {
    @Given("I am in the Sauce Demo website")
    public void init(){
        DriverManager.getDriver().get("https://www.saucedemo.com/");
        DriverManager.getDriver().manage().window().maximize();
    }
}
