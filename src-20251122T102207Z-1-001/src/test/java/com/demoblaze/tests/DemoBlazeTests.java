package com.demoblaze.tests;

import com.demoblaze.base.BaseDriver;
import com.demoblaze.pages.CartPage;
import com.demoblaze.pages.LoginPage;
import com.demoblaze.pages.LogoutPage;
import com.demoblaze.pages.RegisterPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.UUID;

public class DemoBlazeTests extends BaseDriver {
    // Generate unique username for each test run to avoid "user already exists" error
    private static final String TEST_USERNAME = "user_" + System.currentTimeMillis();
    private static final String TEST_PASSWORD = "Test@123456";

    // For debugging: print the username being used
    static {
        System.out.println("=".repeat(60));
        System.out.println("TEST CREDENTIALS FOR THIS RUN:");
        System.out.println("Username: " + TEST_USERNAME);
        System.out.println("Password: " + TEST_PASSWORD);
        System.out.println("=".repeat(60));
    }

    @Test(priority = 1, description = "Scenario 1: User can register with valid data")
    public void testUserRegistration() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SCENARIO 1: User Registration");
        System.out.println("=".repeat(60));

        // Navigate to DemoBlaze
        driver.navigate().to("https://www.demoblaze.com/");
        RegisterPage registerPage = new RegisterPage(driver, wait);

        // Register user
        boolean registrationSuccess = registerPage.registerUser(TEST_USERNAME, TEST_PASSWORD);

        // Verify registration was successful
        Assert.assertTrue(registrationSuccess, "User registration failed");

        System.out.println("✓ Scenario 1 PASSED: User successfully registered");
        System.out.println("  - Username: " + TEST_USERNAME);
        System.out.println("  - Password: " + TEST_PASSWORD);
    }

    @Test(priority = 2, description = "Scenario 2: User can login with valid credentials")
    public void testUserLogin() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SCENARIO 2: User Login");
        System.out.println("=".repeat(60));

        // Navigate to DemoBlaze
        driver.navigate().to("https://www.demoblaze.com/");
        LoginPage loginPage = new LoginPage(driver, wait);

        // Login with registered credentials
        boolean loginSuccess = loginPage.loginUser(TEST_USERNAME, TEST_PASSWORD);

        // Verify login was successful
        Assert.assertTrue(loginSuccess, "User login failed");

        // Verify that the logged-in username is correct
        Assert.assertTrue(loginPage.isUsernameCorrect(TEST_USERNAME),
                "Logged-in username does not match expected username: " + TEST_USERNAME);

        String welcomeMessage = loginPage.getWelcomeMessage();
        System.out.println("✓ Scenario 2 PASSED: User successfully logged in");
        System.out.println("  - Username verified: " + TEST_USERNAME);
        System.out.println("  - Welcome message: " + welcomeMessage);
    }

    @Test(priority = 3, description = "Scenario 3: User can successfully create an order for Apple monitor 24")
    public void testCreateOrder() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SCENARIO 3: Create Order");
        System.out.println("=".repeat(60));

        // Navigate to DemoBlaze
        driver.navigate().to("https://www.demoblaze.com/");
        LoginPage loginPage = new LoginPage(driver, wait);

        // Login first (user must be logged in to place order)
        boolean loginSuccess = loginPage.loginUser(TEST_USERNAME, TEST_PASSWORD);

        // Verify login and correct username before creating order
        Assert.assertTrue(loginSuccess, "User login failed - cannot proceed with order");
        Assert.assertTrue(loginPage.isUsernameCorrect(TEST_USERNAME),
                "Logged-in username does not match: " + TEST_USERNAME);

        CartPage cartPage = new CartPage(driver, wait);

        // Order details
        String productName = "Apple monitor 24";
        String name = "Test User";
        String country = "Egypt";
        String city = "Cairo";
        String card = "1234567890123456";
        String month = "12";
        String year = "2025";

        // Create order
        boolean orderSuccess = cartPage.createOrder(productName, name, country, city, card, month, year);

        // Verify order was successful
        Assert.assertTrue(orderSuccess, "Order creation failed");

        System.out.println("✓ Scenario 3 PASSED: Order successfully created");
        System.out.println("  - Product: " + productName);
        System.out.println("  - Customer: " + name);
        System.out.println("  - Delivery: " + city + ", " + country);
        System.out.println("  - Ordered by: " + TEST_USERNAME);
    }

    @Test(priority = 4, description = "Scenario 4: User can logout")
    public void testUserLogout() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SCENARIO 4: User Logout");
        System.out.println("=".repeat(60));

        // Navigate to DemoBlaze
        driver.navigate().to("https://www.demoblaze.com/");
        LoginPage loginPage = new LoginPage(driver, wait);

        // Login first
        boolean loginSuccess = loginPage.loginUser(TEST_USERNAME, TEST_PASSWORD);

        // Verify login
        Assert.assertTrue(loginSuccess, "User login failed");
        Assert.assertTrue(loginPage.isUsernameCorrect(TEST_USERNAME),
                "Logged-in username does not match: " + TEST_USERNAME);

        // Now logout
        LogoutPage logoutPage = new LogoutPage(driver, wait);
        boolean logoutSuccess = logoutPage.logout();

        // Verify logout was successful
        Assert.assertTrue(logoutSuccess, "User logout failed");

        System.out.println("✓ Scenario 4 PASSED: User successfully logged out");
        System.out.println("  - Username: " + TEST_USERNAME);
        System.out.println("  - Session ended");
        System.out.println("=".repeat(60) + "\n");
    }
}
