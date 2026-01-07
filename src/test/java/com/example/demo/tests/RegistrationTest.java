package com.example.demo.tests;

import com.example.demo.pages.RegisterPage;
import com.example.demo.utils.BaseTest;
import com.example.demo.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegistrationTest extends BaseTest {

    @Test(priority = 1, description = "Verify registration page loads")
    public void testRegistrationPageLoads() {
        driver.get(ConfigReader.getBaseUrl() + "/register");
        RegisterPage registerPage = new RegisterPage(driver);
        
        Assert.assertTrue(driver.getCurrentUrl().contains("/register"), 
            "Should be on registration page");
    }

    @Test(priority = 2, description = "Test successful user registration")
    public void testSuccessfulRegistration() {
        driver.get(ConfigReader.getBaseUrl() + "/register");
        RegisterPage registerPage = new RegisterPage(driver);
        
        String timestamp = String.valueOf(System.currentTimeMillis());
        String email = "testuser" + timestamp + "@example.com";
        
        registerPage.registerUser(
            "Test Company " + timestamp,
            "Test Contact",
            email,
            "+1234567890",
            "Test123!"
        );
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/login") || currentUrl.contains("/products"), 
            "Should redirect after successful registration");
    }

    @Test(priority = 3, description = "Test registration with missing fields")
    public void testRegistrationWithMissingFields() {
        driver.get(ConfigReader.getBaseUrl() + "/register");
        RegisterPage registerPage = new RegisterPage(driver);
        
        registerPage.enterCompanyName("Test Company");
        registerPage.clickSubmit();
        
        Assert.assertTrue(driver.getCurrentUrl().contains("/register"), 
            "Should stay on registration page when validation fails");
    }

    @Test(priority = 4, description = "Test navigation to login from register page")
    public void testNavigateToLoginFromRegister() {
        driver.get(ConfigReader.getBaseUrl() + "/register");
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.clickLoginHere();
        
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"), 
            "Should navigate to login page");
    }
}

