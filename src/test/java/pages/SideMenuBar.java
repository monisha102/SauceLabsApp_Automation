package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SideMenuBar {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public SideMenuBar(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(60));
    }

    private By menuBtn = AppiumBy.androidUIAutomator(
            "new UiSelector().className(\"android.widget.ImageView\").instance(1)");
    private By logoutBtn = By.xpath("//android.widget.TextView[@text=\"LOGOUT\"]");

    public void logout() {
        // Wait for menu button to be clickable
        WebElement menu = wait.until(ExpectedConditions.elementToBeClickable(menuBtn));
        menu.click();

        // Wait for logout button to be visible & clickable
        WebElement logout = wait.until(ExpectedConditions.elementToBeClickable(logoutBtn));
        logout.click();
    }
}
