package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class BasePage {
    WebDriver driver;

    @FindBy(className = "bm-burger-button")
    WebElement menuButton;

    @FindBy(className = "bm-item")
    List<WebElement> menuItems;

    public BasePage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


    public void clickMenuButton(){
        menuButton.click();
    }

    public boolean ItemIsOnMenuBar(String itemName){

        for (WebElement item : menuItems){
//            System.out.println(item.getText());

//
            if (item.getText().equalsIgnoreCase(itemName)) {
                return true;
            }
        }
        return false;

    }
}
