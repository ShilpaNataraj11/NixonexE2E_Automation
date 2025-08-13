package com.nixonex.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.nixonex.base.BaseTest;
import com.nixonex.pages.LoginPage;
import com.nixonex.pages.ProductPage;
import com.nixonex.pages.CartPage;
import com.nixonex.pages.CheckoutPage;

public class CheckoutTest extends BaseTest {

    @Test
    public void testCheckoutAndPlaceOrder() {
        ExtentTest test = extent.createTest("Checkout and Place Order Test")
                .assignCategory("E2E", "Checkout");

        try {
            // Step 1: Login
            LoginPage loginPage = new LoginPage(driver);
            loginPage.openLoginPopup();
            test.log(Status.INFO, "Opened login popup");

            loginPage.enterUsername("ShilpaNataraj");
            loginPage.enterPassword("ShilpaNataraj");
            loginPage.clickLogin();
            test.log(Status.PASS, "Logged in successfully with username: ShilpaNataraj");

            // Step 2: Add product to cart
            ProductPage productPage = new ProductPage(driver);
            productPage.selectCategory("Phones");
            test.log(Status.INFO, "Selected category: Phones");

            productPage.selectProduct("Samsung galaxy s6");
            test.log(Status.INFO, "Selected product: Samsung galaxy s6");

            CartPage cartPage = new CartPage(driver);
            cartPage.clickAddToCart();
            test.log(Status.PASS, "Clicked 'Add to Cart'");

            cartPage.handleCartAlert();
            test.log(Status.PASS, "Handled add to cart alert");

            cartPage.goToCart();
            test.log(Status.PASS, "Navigated to Cart page");

            // Step 3: Checkout
            CheckoutPage checkoutPage = new CheckoutPage(driver);
            checkoutPage.clickPlaceOrder();
            test.log(Status.PASS, "Clicked 'Place Order'");

            checkoutPage.fillOrderForm("Shilpa", "India", "bengaluru", "1234567890123456", "12", "2025");
            test.log(Status.PASS, "Filled order form");

            // Step 4: Verify confirmation
            String confirmation = checkoutPage.confirmPurchase();
            test.log(Status.INFO, "Order confirmation: " + confirmation);

            Assert.assertTrue(confirmation.contains("Id"), "Order confirmation ID missing!");
            Assert.assertTrue(confirmation.contains("Amount"), "Order amount missing!");

            test.log(Status.PASS, "Order placed successfully and confirmation validated");

        } catch (AssertionError ae) {
            test.log(Status.FAIL, "Assertion failed: " + ae.getMessage());
            throw ae;
        } catch (Exception e) {
            test.log(Status.FAIL, "Test failed due to exception: " + e.getMessage());
            throw e;
        }
    }
}
