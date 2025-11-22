package com.demoblaze.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegisterPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By signUpLink = By.id("signin2");
    private By usernameField = By.id("sign-username");
    private By passwordField = By.id("sign-password");
    private By signUpButton = By.xpath("//button[@onclick='register()']");
    private By closeButton = By.xpath("//div[@id='signInModal']//button[@class='btn btn-secondary']");

    public RegisterPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void clickSignUpLink() {
        wait.until(ExpectedConditions.elementToBeClickable(signUpLink)).click();
    }

    public void enterUsername(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField)).clear();
        driver.findElement(usernameField).sendKeys(username);
    }

    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).clear();
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickSignUpButton() {
        driver.findElement(signUpButton).click();
    }

    public String getAlertTextAndAccept() {
        try {
            // Wait for alert to be present
            wait.until(ExpectedConditions.alertIsPresent());
            Alert alert = driver.switchTo().alert();
            String alertText = alert.getText();
            alert.accept();
            return alertText;
        } catch (Exception e) {
            System.out.println("No alert present: " + e.getMessage());
            return "";
        }
    }

    public boolean registerUser(String username, String password) {
        try {
            clickSignUpLink();
            // Wait for modal to be visible
            wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));
            enterUsername(username);
            enterPassword(password);
            clickSignUpButton();

            // Get alert text and check for success
            String alertText = getAlertTextAndAccept();

            // Wait for modal to close
            Thread.sleep(500);

            // Return true if registration was successful
            return alertText.contains("Sign up successful") || alertText.contains("successful");
        } catch (Exception e) {
            System.out.println("Registration error: " + e.getMessage());
            return false;
        }
    }
}
