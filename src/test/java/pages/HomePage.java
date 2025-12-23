package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HomePage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    private By cartIcon = AppiumBy.accessibilityId("test-Cart");
    private By homepageHeader = AppiumBy.androidUIAutomator("new UiSelector().text(\"PRODUCTS\")");
    private By homeAddToCartBtn = AppiumBy.androidUIAutomator("new UiSelector().text(\"ADD TO CART\").instance(0)");

    public HomePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openProductByIndex(int index) {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                AppiumBy.xpath("//*[contains(@content-desc,'test-Item')]")
        ));

        List<WebElement> products = driver.findElements(
                AppiumBy.xpath("//*[contains(@content-desc,'test-Item')]")
        );

        if (products.isEmpty()) throw new IllegalStateException("No products found");
        if (index >= products.size()) throw new IllegalArgumentException("Invalid product index");

        products.get(index).click();
    }

    public void scrollToProduct(String productName) {
        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(new UiSelector().text(\"" + productName + "\"))"
                )
        );
    }

    public void scrollUpToProduct(String productName) {
        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".setAsVerticalList()" +        // ensures vertical scrolling
                                ".scrollBackward()" +           // scrolls up
                                ".scrollIntoView(new UiSelector().text(\"" + productName + "\"))"
                )
        );
    }

    public void addToCartHomepage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(homeAddToCartBtn));
        driver.findElement(homeAddToCartBtn).click();
    }

    public CartPage openCart() {
        // Ensure we are on home page
        wait.until(ExpectedConditions.visibilityOfElementLocated(homepageHeader));

        // Click cart icon
        driver.findElement(cartIcon).click();

        // Wait for cart page to load
        CartPage cartPage = new CartPage(driver);
        By cartHeader = AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Cart\")");
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartPage.getCartHeader()));

        // Return CartPage object
        return new CartPage(driver);
    }


}
