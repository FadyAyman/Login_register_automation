package com.demoblaze.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By loginLink = By.id("login2");
    private By emailField = By.id("loginusername");
    private By passwordField = By.id("loginpassword");
    private By loginButton = By.xpath("//button[@onclick='logIn()']");
    private By welcomeMessage = By.id("nameofuser");

    public LoginPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void clickLoginLink() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
    }

    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).clear();
        driver.findElement(emailField).sendKeys(email);
    }

    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).clear();
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    public String dismissAlert() {
        try {
            wait.until(ExpectedConditions.alertIsPresent());
            Alert alert = driver.switchTo().alert();
            String alertText = alert.getText();
            alert.accept();
            return alertText;
        } catch (Exception e) {
            // No alert means successful login
            return "";
        }
    }

    public boolean isLoginSuccessful() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeMessage));
            String welcomeText = driver.findElement(welcomeMessage).getText();
            return !welcomeText.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public String getWelcomeMessage() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeMessage));
            return driver.findElement(welcomeMessage).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isUsernameCorrect(String expectedUsername) {
        try {
            String welcomeText = getWelcomeMessage();
            // Welcome message format: "Welcome username"
            return welcomeText.contains(expectedUsername);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean loginUser(String email, String password) {
        try {
            clickLoginLink();
            // Wait for modal to be visible
            wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));
            enterEmail(email);
            enterPassword(password);
            clickLoginButton();

            // Check for error alert
            String alertText = dismissAlert();

            // If there's an alert with error message, login failed
            if (!alertText.isEmpty() && (alertText.contains("Wrong password") || alertText.contains("does not exist"))) {
                System.out.println("Login failed: " + alertText);
                return false;
            }

            // Wait a bit and check if login was successful
            Thread.sleep(1000);
            return isLoginSuccessful();
        } catch (Exception e) {
            System.out.println("Login error: " + e.getMessage());
            return false;
        }
    }
}
