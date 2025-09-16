package pages;

import com.mongodb.assertions.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class HomePage {
    WebDriver driver;
    BasePage basePage;

    public HomePage(WebDriver driver){
        this.driver = driver;
        basePage = new BasePage(driver);
        PageFactory.initElements(driver, this);
    }
    @FindBy(className = "app_logo")
    WebElement SauceDemoTitle;



    @FindBy(className = "inventory_item_name")
    List<WebElement> productsTitle;

    @FindBy(className = "inventory_details_container")
    WebElement productDetails;
    @FindBy(id = "back-to-products")
    WebElement backToProductsButton;

    @FindBy(className = "shopping_cart_link")
    WebElement cartIcon;

    @FindBy(className = "inventory_item_img")
    List<WebElement> productImages;
//    public void getProductImages(){
//        for(int i=0; i<6; i++) {
//            WebElement productTite = driver.findElement(By.cssSelector("#item_" + i + "_title_link"));
//            productImages.add(productTite);
//        }
//
//    }

    public boolean productImgAreDisplayed(){
//        for(int i=0; i<6; i++) {
//            WebElement productTite = driver.findElement(By.cssSelector("#item_" + i + "_title_link"));
//            productImages.add(productTite);
//        }
        for (WebElement productImg : productImages){
            if(!productImg.isDisplayed()) return true;
        }
        return false;
    }
//    List<WebElement> productNames;
//    public List<WebElement> getproductNames(){
//        for(int i=0; i<6; i++) {
//            WebElement productTite = driver.findElement(By.cssSelector("#item_" + i + "_title_link"));
//            productNames.add(productTite);
//        }
//        return productNames;
//    }
//    @FindBy(className = "bm-burger-button")
//    WebElement menuBtn;


//    @FindBy(className = "bm-item")
//    List<WebElement> menuItems;

    @FindBy(className = "inventory_item_price")
    List<WebElement> prodPrices;


//    @FindBy(css = "#inventory_container > div > div:nth-child(2) > div.inventory_item_description > div.pricebar > div")
//    WebElement prodPrice;


    public boolean verifyThatLogoIsDisplayed(){
        if (SauceDemoTitle.isDisplayed()){
            return true;
        }
        return false;
    }

    public void clickMenuButton(){
        basePage.clickMenuButton();
    }



    public boolean ItemsDisplayedOnMenuBar(String item){
        return basePage.ItemIsOnMenuBar(item);
    }
//    public boolean ItemIsOnMenuBar(String itemName){
//
//        for (WebElement item : menuItems){
////            System.out.println(item.getText());
//
////
//            if (item.getText().equalsIgnoreCase(itemName)) {
//                return true;
//            }
//        }
//        return false;
//
//    }

    public boolean productHasPriceDisplayed(){
        for (WebElement prodPrice : prodPrices){
            if(!prodPrice.isDisplayed()){
                return false;
            }
        }
        return true;
    }

    public void clickCartIcon(){
        cartIcon.click();
    }

    public void addProductToCart(String productName){
        // add-to-cart-sauce-labs-bolt-t-shirt
        // sauce labs bolt t-shirt
        String productId = "add-to-cart-"+productName.replace(" ", "-").toLowerCase();
        WebElement productAddToCartButton = driver.findElement(By.id(productId));
        productAddToCartButton.click();
    }

//    public void clickProductName(String prodName){
//
//        for (WebElement productName : productNames){
//            if(productName.getText().equalsIgnoreCase(prodName)){
//                productName.click();
//            }
//        }
//    }
//    public boolean productDetailsIsDisplayed(){
//        return productDetails.isDisplayed();
//    }



}
