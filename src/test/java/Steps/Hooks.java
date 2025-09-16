package Steps;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import org.openqa.selenium.WebDriver;
import utilities.DriverManager;

public class Hooks{

//    @AfterAll
    public void closeWindow(){
        DriverManager.driver.quit();
    }
}
