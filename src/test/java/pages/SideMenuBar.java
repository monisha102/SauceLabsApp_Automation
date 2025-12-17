package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class SideMenuBar {


        private AndroidDriver driver;

        public SideMenuBar(AndroidDriver driver) {
            this.driver = driver;
        }

        private By menuBtn = AppiumBy.androidUIAutomator(
                        "new UiSelector().className(\"android.widget.ImageView\").instance(1)");

        private By logoutBtn = By.xpath("//android.widget.TextView[@text=\"LOGOUT\"]");

        public void logout() {
            driver.findElement(menuBtn).click();
            driver.findElement(logoutBtn).click();
        }
    }

