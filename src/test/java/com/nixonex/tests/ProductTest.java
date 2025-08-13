package com.nixonex.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.nixonex.base.BaseTest;
import com.nixonex.pages.LoginPage;
import com.nixonex.pages.ProductPage;

public class ProductTest extends BaseTest {

    @Test
    public void testProductSearchAndView() {
        try {
            test.info("Starting Product Search and View Test");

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

            // Step 2: Select Category and Product
            ProductPage productPage = new ProductPage(driver);
            test.info("Selecting category: Phones");
            productPage.selectCategory("Phones");
            test.addScreenCaptureFromPath(takeScreenshotWithStepName("Category_Phones_Selected"));

            test.info("Selecting product: Samsung galaxy s6");
            productPage.selectProduct("Samsung galaxy s6");
            test.addScreenCaptureFromPath(takeScreenshotWithStepName("Samsung_galaxy_s6_Selected"));

            // Step 3: Assertions
            String title = productPage.getProductTitle();
            String price = productPage.getProductPrice();
            String description = productPage.getProductDescription();

            test.info("Verifying product details");
            Assert.assertTrue(title.contains("Samsung galaxy s6"), "Product title mismatch!");
            Assert.assertTrue(price.length() > 0, "Price not displayed!");
            Assert.assertTrue(description.length() > 0, "Description not displayed!");

            test.pass("Product search and view successful");
            test.addScreenCaptureFromPath(takeScreenshotWithStepName("Product_Details_Displayed"));

        } catch (Exception e) {
            test.fail("Exception occurred during Product Test: " + e.getMessage());
            try {
                test.addScreenCaptureFromPath(takeScreenshotWithStepName("ProductTest_Failure"));
            } catch (Exception ex) {
                test.fail("Failed to capture failure screenshot: " + ex.getMessage());
            }
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }
}
