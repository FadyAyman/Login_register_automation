package com.demoblaze.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Locators for product search
    private By addToCartButton = By.xpath("//a[@class='btn btn-success btn-lg']");
    private By cartLink = By.id("cartur");

    // Locators for checkout
    private By placeOrderButton = By.xpath("//button[contains(text(), 'Place Order')]");
    private By nameField = By.id("name");
    private By countryField = By.id("country");
    private By cityField = By.id("city");
    private By cardField = By.id("card");
    private By monthField = By.id("month");
    private By yearField = By.id("year");
    private By purchaseButton = By.xpath("//button[@onclick='purchaseOrder()']");
    private By successMessage = By.xpath("//h2[contains(text(), 'Thank you')]");
    private By okButton = By.xpath("//button[contains(text(), 'OK')]");

    public CartPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void searchProduct(String productName) {
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText(productName))).click();
    }

    public void clickAddToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
    }

    public void handleAlert() {
        try {
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
            Thread.sleep(500);
        } catch (Exception e) {
            System.out.println("No alert to handle: " + e.getMessage());
        }
    }

    public void viewCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
    }

    public void clickPlaceOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(placeOrderButton)).click();
    }

    public void fillOrderDetails(String name, String country, String city,
                                 String card, String month, String year) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField)).clear();
        driver.findElement(nameField).sendKeys(name);
        driver.findElement(countryField).sendKeys(country);
        driver.findElement(cityField).sendKeys(city);
        driver.findElement(cardField).sendKeys(card);
        driver.findElement(monthField).sendKeys(month);
        driver.findElement(yearField).sendKeys(year);
    }

    public void clickPurchaseButton() {
        wait.until(ExpectedConditions.elementToBeClickable(purchaseButton)).click();
    }

    public boolean isOrderSuccessful() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage));
            return driver.findElement(successMessage).isDisplayed();
        } catch (Exception e) {
            System.out.println("Order success check failed: " + e.getMessage());
            return false;
        }
    }

    public void clickOkButton() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(okButton)).click();
        } catch (Exception e) {
            System.out.println("OK button not found: " + e.getMessage());
        }
    }

    public boolean createOrder(String productName, String name, String country,
                               String city, String card, String month, String year) {
        try {
            searchProduct(productName);
            // Wait for product page to load
            Thread.sleep(1000);
            clickAddToCart();
            handleAlert();
            // Navigate back or go to home
            driver.navigate().to("https://www.demoblaze.com/");
            Thread.sleep(1000);
            viewCart();
            Thread.sleep(1000);
            clickPlaceOrder();
            Thread.sleep(500);
            fillOrderDetails(name, country, city, card, month, year);
            clickPurchaseButton();
            Thread.sleep(2000);

            boolean success = isOrderSuccessful();
            if (success) {
                clickOkButton();
            }
            return success;
        } catch (Exception e) {
            System.out.println("Create order error: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}
