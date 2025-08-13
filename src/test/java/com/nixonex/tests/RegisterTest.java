package com.nixonex.tests;

import com.nixonex.base.BaseTest;
import com.nixonex.pages.RegisterPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.io.IOException;

public class RegisterTest extends BaseTest {

    @Test
    public void verifyUserRegistration() throws IOException {
        RegisterPage registerPage = new RegisterPage(driver);

        // Step 1: Prepare test data
        String uniqueUsername = "user" + System.currentTimeMillis();
        String password = "Test@123";
        test.info("Starting registration for username: " + uniqueUsername)
            .addScreenCaptureFromPath(takeScreenshotWithStepName("Open_Registration_Page"));

        // Step 2: Fill registration form
        registerPage.registerUser(uniqueUsername, password);
        test.info("Entered registration details")
            .addScreenCaptureFromPath(takeScreenshotWithStepName("Form_Filled"));

       // Step 3: Wait for alert
        try { Thread.sleep(2000); } catch (InterruptedException e) { e.printStackTrace(); }
        String alertText = registerPage.getAlertText();
        registerPage.acceptAlert(); // close it first

        // Now take screenshot
        test.info("Captured alert message: " + alertText)
            .addScreenCaptureFromPath(takeScreenshotWithStepName("Alert_Displayed"));

        // Step 5: Validate result
        Assert.assertTrue(alertText.contains("Sign up successful") ||
                          alertText.contains("already exists"),
                          "Unexpected alert message: " + alertText);
        test.pass("Registration test completed successfully.")
            .addScreenCaptureFromPath(takeScreenshotWithStepName("Registration_Completed"));
    }
}
