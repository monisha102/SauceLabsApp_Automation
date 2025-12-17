package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class LoginPage {

    private final AndroidDriver driver;

    // Correct native app locators

    private final By usernameField = AppiumBy.accessibilityId("test-Username");
    private final By passwordField = AppiumBy.accessibilityId("test-Password");
    private final By loginBtn = By.xpath("//android.widget.TextView[@text=\"LOGIN\"]");
    private final By errorMsg = By.xpath("//android.widget.TextView[@text=\"Username and password do not match any user in this service.\"]");

    public LoginPage(AndroidDriver driver) {
        this.driver = driver;
    }

    public void enterUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void tapLogin() {
        driver.findElement(loginBtn).click();
    }

    public String getErrorText() {
        return driver.findElement(errorMsg).getText();
    }
}
