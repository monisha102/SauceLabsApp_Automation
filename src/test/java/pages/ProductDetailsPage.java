package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductDetailsPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public ProductDetailsPage(AndroidDriver driver) {
        this.driver = driver;
        // Wait up to 10 seconds for elements to appear
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void scrollToProduct(String productName) {
        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(new UiSelector().textContains(\"ADD TO CART\"))"
                )
        );
    }

    private By addToCartBtn = By.xpath("//android.widget.TextView[@text='ADD TO CART']");
    private By removeBtn = By.xpath("//android.widget.TextView[@text='REMOVE']");
    private By backBtn = By.xpath("//android.widget.TextView[@text='BACK TO PRODUCTS']");

    public void addToCart() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(addToCartBtn));
        driver.findElement(addToCartBtn).click();
    }

    public void removeItem() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(removeBtn));
        driver.findElement(removeBtn).click();
    }

    public void goBackToProducts() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(backBtn));
        driver.findElement(backBtn).click();
    }
}
