package com.example.demo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    @FindBy(linkText = "Register")
    private WebElement registerLink;

    @FindBy(linkText = "Login")
    private WebElement loginLink;

    @FindBy(linkText = "View products")
    private WebElement viewProductsLink;

    @FindBy(linkText = "Get started")
    private WebElement getStartedLink;

    @FindBy(css = ".hero h1")
    private WebElement heroTitle;

    @FindBy(css = ".hero-subtitle")
    private WebElement heroSubtitle;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void clickRegister() {
        click(registerLink);
    }

    public void clickLogin() {
        click(loginLink);
    }

    public void clickViewProducts() {
        click(viewProductsLink);
    }

    public void clickGetStarted() {
        click(getStartedLink);
    }

    public String getHeroTitle() {
        return getText(heroTitle);
    }

    public String getHeroSubtitle() {
        try {
            return getText(heroSubtitle);
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isRegisterLinkDisplayed() {
        return isDisplayed(registerLink);
    }

    public boolean isLoginLinkDisplayed() {
        return isDisplayed(loginLink);
    }
}

