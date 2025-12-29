package tests;

import base.BaseTest;
import io.appium.java_client.android.AndroidDriver;

import org.testng.annotations.Test;
import pages.*;

public class CompletePurchaseTest extends BaseTest {
    @Test
    public void completePurchaseTest() {

        //AndroidDriver driver;

        HomePage homePage = new HomePage(driver);
        ProductDetailsPage details = new ProductDetailsPage(driver);
        CartPage cart = new CartPage(driver);
        CheckoutInfoPage info = new CheckoutInfoPage(driver);
        CheckoutOverviewPage overview = new CheckoutOverviewPage(driver);
        CheckoutCompletePage complete = new CheckoutCompletePage(driver);
        SideMenuBar menu = new SideMenuBar(driver);

        LoginPage loginPage = new LoginPage(driver);  // pass driver
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.tapLogin();

        // 1–3
        homePage.openProductByIndex(2);
        details.scrollToProduct("ADD TO CART");
        details.addToCart();
        details.goBackToProducts();

        // 4–8
        homePage.scrollToProduct("Sauce Labs Fleece Jacket");
        homePage.openProductByIndex(5);
        details.scrollToProduct("ADD TO CART");
        details.addToCart();
        details.removeItem();
        details.goBackToProducts();

        // 9–11
        homePage.openCart();
        cart.removeItem();
        cart.continueShopping();

        // 12–13
        //homePage.openProductByIndex(1);
        homePage.scrollUpToProduct("Sauce Labs Backpack");
        homePage.addToCartHomepage();
        homePage.openCart();

        // 14–18
        cart.checkout();
        info.fillDetails("Monisha", "QA", "1207");
        info.continueCheckout();
        overview.scrollToProduct("FINISH");
        overview.finishCheckout();
        complete.backHome();

        // 19
        menu.logout();
    }

}
