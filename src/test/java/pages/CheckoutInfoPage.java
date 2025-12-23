package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutInfoPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    private By firstName = AppiumBy.accessibilityId("test-First Name");
    private By lastName = AppiumBy.accessibilityId("test-Last Name");
    private By zipCode = AppiumBy.accessibilityId("test-Zip/Postal Code");
    private By continueBtn = By.xpath("//android.widget.TextView[@text='CONTINUE']");

    public CheckoutInfoPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void fillDetails(String f, String l, String z) {
        driver.findElement(firstName).sendKeys(f);
        driver.findElement(lastName).sendKeys(l);
        driver.findElement(zipCode).sendKeys(z);
    }

    public void continueCheckout() {
        driver.findElement(continueBtn).click();
    }
}
