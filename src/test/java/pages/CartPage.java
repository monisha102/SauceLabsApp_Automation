package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class CartPage {

    private AndroidDriver driver;

    public CartPage(AndroidDriver driver) {
        this.driver = driver;
    }

    private By removeBtn = By.xpath("//android.widget.TextView[@text=\"REMOVE\"]");
    private By checkoutBtn = By.xpath("//android.widget.TextView[@text=\"CHECKOUT\"]");
    private By continueShoppingBtn = By.xpath("//android.widget.TextView[@text=\"CONTINUE SHOPPING\"]");
    public void removeItem() {
        driver.findElements(removeBtn).get(0).click();
    }

    public void continueShopping() {
        driver.findElement(continueShoppingBtn).click();
    }

    public void checkout() {
        driver.findElement(checkoutBtn).click();
    }
}
