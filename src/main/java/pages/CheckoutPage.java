package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CheckoutPage {

    WebDriver driver;

    BasePage basePage;
    public CheckoutPage(WebDriver driver){
        this.driver = driver;
        basePage = new BasePage(driver);
        PageFactory.initElements(driver, this);
    }


//    @FindBy(className = "bm-burger-button")
//    WebElement menuButton;


    @FindBy(className = "bm-item")
    List<WebElement> menuItems;
    @FindBy(id = "first-name")
    WebElement firstName;

    @FindBy(id = "last-name")
    WebElement lastname;

    @FindBy(id = "postal-code")
    WebElement postalCode;

    @FindBy(id = "continue")
    WebElement ContinueButton;

    public void clickMenubtn(){
        basePage.clickMenuButton();
    }
    public boolean ItemIsDisplayedOnMenuBar(String itemName){
        return basePage.ItemIsOnMenuBar(itemName);
    }
    public void fillNameField(String name){
        firstName.sendKeys(name);
    }

    public void fillLastNameField(String lastName){
        lastname.sendKeys(lastName);

    }
    public void fillZipCodeField(String code){
        postalCode.sendKeys(code);
    }
    public void clickButton(){
        ContinueButton.click();
    }
}
