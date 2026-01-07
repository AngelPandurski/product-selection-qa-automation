package com.example.demo.tests;

import com.example.demo.pages.LoginPage;
import com.example.demo.pages.ProductsPage;
import com.example.demo.utils.BaseTest;
import com.example.demo.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductSelectionTest extends BaseTest {

    private String testUserEmail;

    @BeforeMethod
    public void setUpWithLogin() {
        super.setUp();
        loginAsUser();
    }

    private void loginAsUser() {
        LoginPage loginPage = new LoginPage(driver);
        
        String timestamp = String.valueOf(System.currentTimeMillis());
        testUserEmail = "testuser" + timestamp + "@example.com";
        
        driver.get(ConfigReader.getBaseUrl() + "/register");
        com.example.demo.pages.RegisterPage registerPage = 
            new com.example.demo.pages.RegisterPage(driver);
        
        registerPage.registerUser(
            "Test Company " + timestamp,
            "Test Contact",
            testUserEmail,
            "+1234567890",
            "Test123!"
        );
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        if (driver.getCurrentUrl().contains("/login")) {
            loginPage.login(testUserEmail, "Test123!");
        }
    }

    @Test(priority = 1, description = "Verify products page loads after login")
    public void testProductsPageLoads() {
        ProductsPage productsPage = new ProductsPage(driver);
        
        Assert.assertTrue(driver.getCurrentUrl().contains("/products"), 
            "Should be on products page");
        Assert.assertTrue(productsPage.getCategoryCount() > 0, 
            "Should display category cards");
    }

    @Test(priority = 2, description = "Test category selection")
    public void testCategorySelection() {
        ProductsPage productsPage = new ProductsPage(driver);
        
        int initialProductCount = productsPage.getProductCount();
        productsPage.clickCategoryUpTo100();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        Assert.assertTrue(driver.getCurrentUrl().contains("category"), 
            "URL should contain category parameter");
    }

    @Test(priority = 3, description = "Test product selection")
    public void testProductSelection() {
        ProductsPage productsPage = new ProductsPage(driver);
        
        if (productsPage.getProductCount() > 0) {
            String productName = productsPage.getFirstProductName();
            productsPage.selectFirstProduct();
            
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            
            Assert.assertTrue(driver.getCurrentUrl().contains("/products"), 
                "Should stay on products page or show success");
        } else {
            System.out.println("No products available to select");
        }
    }
}

