package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class CheckoutOverviewPage {

    private AndroidDriver driver;
    private By finishBtn = By.xpath("//android.widget.TextView[@text='FINISH']");

    public CheckoutOverviewPage(AndroidDriver driver) {
        this.driver = driver;
    }

    public void scrollToFinish() {
        driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(new UiSelector().text(\"FINISH\"))"
                )
        );
    }

    public void finishCheckout() {
        driver.findElement(finishBtn).click();
    }
}
