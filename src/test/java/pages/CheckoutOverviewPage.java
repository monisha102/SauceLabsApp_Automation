package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutOverviewPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    private By finishBtn = By.xpath("//android.widget.TextView[@text='FINISH']");
    private By overviewHeader = AppiumBy.androidUIAutomator("new UiSelector().text(\"CHECKOUT: OVERVIEW\")");

    public CheckoutOverviewPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void scrollToProduct(String productName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(overviewHeader));
        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(new UiSelector().text(\"" + productName + "\"))"
                )
        );
    }

    public void finishCheckout() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(finishBtn));
        driver.findElement(finishBtn).click();
    }
}
