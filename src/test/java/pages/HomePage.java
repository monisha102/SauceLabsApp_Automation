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

    public HomePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(60));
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

    public CartPage openCart() {
        driver.findElement(cartIcon).click();
        CartPage cartPage = new CartPage(driver);
        wait.until(ExpectedConditions.presenceOfElementLocated(cartPage.getCartHeader()));
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartPage.getCartHeader()));
        return cartPage;
    }
}
