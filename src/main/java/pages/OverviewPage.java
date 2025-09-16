package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class OverviewPage {
    WebDriver driver;
    BasePage basePage;

    public OverviewPage(WebDriver driver){
        this.driver = driver;
        basePage = new BasePage(driver);
        PageFactory.initElements(driver, this);
    }

//    @FindBy(className = "bm-burger-button")
//    WebElement menuButton;


    @FindBy(className = "bm-item")
    List<WebElement> menuItems;

    @FindBy(className = "summary_subtotal_label")
    WebElement itemTotal;


    public void clickMenubTn(){
        basePage.clickMenuButton();
    }
    public boolean ItemIsDisplayedOnMenuBar(String itemName){
        return basePage.ItemIsOnMenuBar(itemName);
    }


    public boolean productPriceMatch(String productPrice){
        return itemTotal.getText().equalsIgnoreCase(productPrice);

    }

}
