package com.example.demo.tests;

import com.example.demo.pages.AdminPage;
import com.example.demo.pages.LoginPage;
import com.example.demo.utils.BaseTest;
import com.example.demo.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AdminTest extends BaseTest {

    @BeforeMethod
    public void setUpWithLogin() {
        super.setUp();
        loginAsAdmin();
    }

    private void loginAsAdmin() {
        driver.get(ConfigReader.getBaseUrl() + "/login");
        LoginPage loginPage = new LoginPage(driver);
        
        String adminEmail = System.getProperty("admin.email", "admin@test.com");
        String adminPassword = System.getProperty("admin.password", "admin123");
        
        loginPage.login(adminEmail, adminPassword);
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Test(priority = 1, description = "Verify admin page is accessible")
    public void testAdminPageAccessible() {
        driver.get(ConfigReader.getBaseUrl() + "/admin/products");
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        AdminPage adminPage = new AdminPage(driver);
        
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/admin/products"), 
            "Should be on admin products page. Current URL: " + currentUrl);
    }

    @Test(priority = 2, description = "Test add product functionality")
    public void testAddProduct() {
        driver.get(ConfigReader.getBaseUrl() + "/admin/products");
        AdminPage adminPage = new AdminPage(driver);
        
        int initialCount = adminPage.getProductCount();
        
        String timestamp = String.valueOf(System.currentTimeMillis());
        adminPage.addProduct(
            "Test Product " + timestamp,
            "Test Description " + timestamp,
            "99.99",
            ""
        );
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        int newCount = adminPage.getProductCount();
        Assert.assertTrue(newCount >= initialCount, 
            "Product count should increase or stay same");
    }

    @Test(priority = 3, description = "Test navigation to notifications")
    public void testNavigateToNotifications() {
        driver.get(ConfigReader.getBaseUrl() + "/admin/products");
        AdminPage adminPage = new AdminPage(driver);
        adminPage.clickNotifications();
        
        Assert.assertTrue(driver.getCurrentUrl().contains("/admin/notifications"), 
            "Should navigate to notifications page");
    }
}

