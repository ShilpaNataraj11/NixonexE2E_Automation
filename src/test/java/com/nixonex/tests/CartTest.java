package com.nixonex.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.nixonex.base.BaseTest;
import com.nixonex.pages.LoginPage;
import com.nixonex.pages.ProductPage;
import com.nixonex.pages.CartPage;

public class CartTest extends BaseTest {

    @Test
    public void testAddProductToCart() {
        try {
            test.info("Starting Add Product to Cart Test");

            // Step 1: Login
            LoginPage loginPage = new LoginPage(driver);
            test.info("Opening login popup");
            loginPage.openLoginPopup();
            test.addScreenCaptureFromPath(takeScreenshotWithStepName("Login_Popup_Opened"));

            test.info("Entering username");
            loginPage.enterUsername("ShilpaNataraj");
            test.addScreenCaptureFromPath(takeScreenshotWithStepName("Username_Entered"));

            test.info("Entering password");
            loginPage.enterPassword("ShilpaNataraj");
            test.addScreenCaptureFromPath(takeScreenshotWithStepName("Password_Entered"));

            test.info("Clicking Login button");
            loginPage.clickLogin();
            test.addScreenCaptureFromPath(takeScreenshotWithStepName("Login_Clicked"));

            // Step 2: Navigate to product
            ProductPage productPage = new ProductPage(driver);
            test.info("Selecting category: Phones");
            productPage.selectCategory("Phones");
            test.addScreenCaptureFromPath(takeScreenshotWithStepName("Category_Phones_Selected"));

            test.info("Selecting product: Samsung galaxy s6");
            productPage.selectProduct("Samsung galaxy s6");
            test.addScreenCaptureFromPath(takeScreenshotWithStepName("Samsung_galaxy_s6_Selected"));

            // Step 3: Add to Cart
            CartPage cartPage = new CartPage(driver);
            test.info("Clicking 'Add to Cart' button");
            cartPage.clickAddToCart();
            test.addScreenCaptureFromPath(takeScreenshotWithStepName("AddToCart_Clicked"));

            String alertMsg = cartPage.handleCartAlert();
            test.info("Cart alert message: " + alertMsg);
            Assert.assertTrue(alertMsg.contains("Product added"), "Add to cart alert message mismatch!");

            // Step 4: Go to Cart and Verify
            test.info("Navigating to Cart page");
            cartPage.goToCart();
            test.addScreenCaptureFromPath(takeScreenshotWithStepName("Cart_Page_Opened"));

            boolean productInCart = cartPage.isProductInCart("Samsung galaxy s6");
            Assert.assertTrue(productInCart, "Product not found in cart!");
            test.pass("Product successfully added to cart");
            test.addScreenCaptureFromPath(takeScreenshotWithStepName("Product_Added_To_Cart"));

        } catch (Exception e) {
            test.fail("Exception occurred during Cart Test: " + e.getMessage());
            try {
                test.addScreenCaptureFromPath(takeScreenshotWithStepName("CartTest_Failure"));
            } catch (Exception ex) {
                test.fail("Failed to capture failure screenshot: " + ex.getMessage());
            }
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }
}
