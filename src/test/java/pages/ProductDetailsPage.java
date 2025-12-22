package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductDetailsPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    private By addToCartBtn = AppiumBy.androidUIAutomator("new UiSelector().text(\"ADD TO CART\")");
    private By removeBtn = By.xpath("//android.widget.TextView[@text='REMOVE']");
    private By backBtn = By.xpath("//android.widget.TextView[@text='BACK TO PRODUCTS']");

    public ProductDetailsPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(60));
    }

    public void scrollToProduct(String productName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(addToCartBtn));
        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(new UiSelector().textContains(\"" + productName + "\"))"
                )
        );
    }

    public void addToCart() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(addToCartBtn));
        driver.findElement(addToCartBtn).click();
    }

    public void removeItem() {
        List<WebElement> items = driver.findElements(removeBtn);
        if (!items.isEmpty()) {
            items.get(0).click();
        }
    }

    public void goBackToProducts() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(backBtn));

        var k = driver.findElement(backBtn);

      //  k.click();

       // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));

        // Wait until Home page is visible
//        wait.until(ExpectedConditions.visibilityOfElementLocated(
//                AppiumBy.androidUIAutomator("new UiSelector().text(\"PRODUCTS\")")
//        ));
    }
}
