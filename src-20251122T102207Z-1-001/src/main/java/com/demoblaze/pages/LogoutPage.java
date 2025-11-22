package com.demoblaze.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LogoutPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By logoutLink = By.id("logout2");
    private By loginLink = By.id("login2");

    public LogoutPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void clickLogoutLink() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();
    }

    public boolean isLogoutSuccessful() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(loginLink));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean logout() {
        try {
            clickLogoutLink();
            Thread.sleep(1000); // Give time for logout to process
            return isLogoutSuccessful();
        } catch (Exception e) {
            System.out.println("Logout error: " + e.getMessage());
            return false;
        }
    }
}
