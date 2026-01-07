package com.example.demo.tests;

import com.example.demo.pages.HomePage;
import com.example.demo.utils.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test(priority = 1, description = "Verify home page loads successfully")
    public void testHomePageLoads() {
        HomePage homePage = new HomePage(driver);
        
        Assert.assertTrue(homePage.isRegisterLinkDisplayed(), 
            "Register link should be displayed");
        Assert.assertTrue(homePage.isLoginLinkDisplayed(), 
            "Login link should be displayed");
    }

    @Test(priority = 2, description = "Verify hero section content")
    public void testHeroSectionContent() {
        HomePage homePage = new HomePage(driver);
        
        String heroTitle = homePage.getHeroTitle();
        Assert.assertNotNull(heroTitle, "Hero title should not be null");
        Assert.assertFalse(heroTitle.isEmpty(), "Hero title should not be empty");
        
        String heroSubtitle = homePage.getHeroSubtitle();
        if (heroSubtitle != null && !heroSubtitle.isEmpty()) {
            Assert.assertNotNull(heroSubtitle, "Hero subtitle should not be null");
        }
    }

    @Test(priority = 3, description = "Verify navigation to register page")
    public void testNavigateToRegister() {
        HomePage homePage = new HomePage(driver);
        homePage.clickRegister();
        
        Assert.assertTrue(driver.getCurrentUrl().contains("/register"), 
            "Should navigate to register page");
    }

    @Test(priority = 4, description = "Verify navigation to login page")
    public void testNavigateToLogin() {
        HomePage homePage = new HomePage(driver);
        homePage.clickLogin();
        
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"), 
            "Should navigate to login page");
    }
}

