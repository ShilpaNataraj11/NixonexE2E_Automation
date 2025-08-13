package com.nixonex.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.nixonex.base.BaseTest;
import com.nixonex.pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void testValidLogin() {
        try {
            test.info("Starting Login Test");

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
            test.addScreenCaptureFromPath(takeScreenshotWithStepName("Login_Button_Clicked"));

            test.info("Validating login success");
            Assert.assertTrue(
                loginPage.getWelcomeText().contains("ShilpaNataraj"),
                "Login failed - Username not displayed"
            );
            test.pass("Login successful and username displayed on the page");
            test.addScreenCaptureFromPath(takeScreenshotWithStepName("Login_Success"));

        } catch (Exception e) {
            test.fail("Exception occurred during Login Test: " + e.getMessage());
            try {
                test.addScreenCaptureFromPath(takeScreenshotWithStepName("Login_Failure"));
            } catch (Exception ex) {
                test.fail("Failed to capture screenshot: " + ex.getMessage());
            }
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }
}
