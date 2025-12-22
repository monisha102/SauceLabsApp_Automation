package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class CheckoutCompletePage {

    private AndroidDriver driver;
    private By backHomeBtn = AppiumBy.accessibilityId("test-BACK HOME");

    public CheckoutCompletePage(AndroidDriver driver) {
        this.driver = driver;
    }

    public void backHome() {
        driver.findElement(backHomeBtn).click();
    }
}
