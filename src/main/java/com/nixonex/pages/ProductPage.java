package com.nixonex.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProductPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By categoryPhones = By.linkText("Phones");
    private By categoryLaptops = By.linkText("Laptops");
    private By categoryMonitors = By.linkText("Monitors");
    private By productTitle = By.cssSelector(".name");
    private By productPrice = By.cssSelector(".price-container");
    private By productDescription = By.id("more-information");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void selectCategory(String categoryName) {
        // Wait for login modal to disappear
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("logInModal")));

        By categoryLocator = By.linkText(categoryName);
        wait.until(ExpectedConditions.elementToBeClickable(categoryLocator)).click();
    }

    public void selectProduct(String productName) {
        By productLocator = By.linkText(productName);
        wait.until(ExpectedConditions.elementToBeClickable(productLocator)).click();
    }

    public String getProductTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle)).getText();
    }

    public String getProductPrice() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productPrice)).getText();
    }

    public String getProductDescription() {
        WebElement desc = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#more-information p")));
        return desc.getText();
    }
}
