package tests;

import base.BaseTest;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class LoginTest extends BaseTest {

    @Test
    public void verifyvalidLogin() {

        LoginPage loginPage = new LoginPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 1️⃣ Perform login first
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.tapLogin();

        // 2️⃣ Wait for PRODUCTS title after login
        WebElement productsTitle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        AppiumBy.xpath(
                                "//android.view.ViewGroup[@content-desc=\"test-Menu\"]/android.view.ViewGroup/android.widget.ImageView"
                        )
                )
        );

        // 3️⃣ Assertion
        Assert.assertTrue(productsTitle.isDisplayed(), "Login was not successful");
    }


    @Test
    public void verifyInvalidLogin() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername("wrongUser");
        loginPage.enterPassword("wrongPass");
loginPage.tapLogin();

        Assert.assertEquals(
              loginPage.getErrorText(),
                "Username and password do not match any user in this service.",
                "Username or password do not match any user in this service.that is why login failed."
        );
        //Assert.assertTrue(true);
    }
}