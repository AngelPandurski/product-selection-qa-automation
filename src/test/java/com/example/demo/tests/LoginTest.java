package com.example.demo.tests;

import com.example.demo.pages.LoginPage;
import com.example.demo.pages.ProductsPage;
import com.example.demo.utils.BaseTest;
import com.example.demo.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(priority = 1, description = "Verify login page loads")
    public void testLoginPageLoads() {
        driver.get(ConfigReader.getBaseUrl() + "/login");
        LoginPage loginPage = new LoginPage(driver);
        
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"), 
            "Should be on login page");
    }

    @Test(priority = 2, description = "Test login with invalid credentials")
    public void testLoginWithInvalidCredentials() {
        driver.get(ConfigReader.getBaseUrl() + "/login");
        LoginPage loginPage = new LoginPage(driver);
        
        loginPage.login("invalid@example.com", "wrongpassword");
        
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        Assert.assertTrue(loginPage.isErrorMessageDisplayed() || 
                        driver.getCurrentUrl().contains("/login"), 
            "Should show error or stay on login page");
    }

    @Test(priority = 3, description = "Test navigation to register from login page")
    public void testNavigateToRegisterFromLogin() {
        driver.get(ConfigReader.getBaseUrl() + "/login");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickRegisterHere();
        
        Assert.assertTrue(driver.getCurrentUrl().contains("/register"), 
            "Should navigate to register page");
    }
}

