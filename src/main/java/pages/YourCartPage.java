package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class YourCartPage {
    WebDriver driver;
    BasePage basePage;
    @FindBy(id = "checkout")
    WebElement checkoutButton;

//    @FindBy(className = "bm-burger-button")
//    WebElement menuButton;


//    @FindBy(className = "bm-item")
//    List<WebElement> menuItems;


    public YourCartPage(WebDriver driver){
        this.driver = driver;
        basePage = new BasePage(driver);
        PageFactory.initElements(driver, this);
    }

    public void clickCheckoutButton(){
        checkoutButton.click();
    }

    public void clickMenuButton(){
        basePage.clickMenuButton();
    }

    public boolean ItemIsDisplayedOnMenuBar(String itemName){
        return basePage.ItemIsOnMenuBar(itemName);
    }


}
