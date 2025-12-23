package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CartPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    private By removeBtn = By.xpath("//android.widget.TextView[@text='REMOVE']");
    private By checkoutBtn = By.xpath("//android.widget.TextView[@text='CHECKOUT']");
    private By continueShoppingBtn = By.xpath("//android.widget.TextView[@text='CONTINUE SHOPPING']");
    private By cartHeader = AppiumBy.androidUIAutomator("new UiSelector().text(\"YOUR CART\")");

    public CartPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void removeItem() {
        List<WebElement> items = driver.findElements(removeBtn);
        if (!items.isEmpty()) items.get(0).click();
    }

    public void continueShopping() {
        driver.findElement(continueShoppingBtn).click();
    }

    public void checkout() {
        driver.findElement(checkoutBtn).click();
    }

    public By getCartHeader() {
        return cartHeader;
    }
}
