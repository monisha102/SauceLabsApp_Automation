package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class HomePage {

    private AndroidDriver driver;

    public HomePage(AndroidDriver driver) {
        this.driver = driver;
    }

    private By cartIcon = AppiumBy.accessibilityId("test-Cart");

    public void openProductByIndex(int index) {
        driver.findElements(
                AppiumBy.className("android.widget.ImageView")
        ).get(index).click();
    }



    public void scrollToProduct(String productName) {
        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(new UiSelector().text(\"Sauce Labs Onesie\"))"
                )
        );
    }

    public void openCart() {
        driver.findElement(cartIcon).click();
    }
}
