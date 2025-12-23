package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutCompletePage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    private By backHomeBtn = AppiumBy.accessibilityId("test-BACK HOME");

    public CheckoutCompletePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void backHome() {
        driver.findElement(backHomeBtn).click();
    }
}
