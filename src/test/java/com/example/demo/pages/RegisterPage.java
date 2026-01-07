package com.example.demo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage {

    @FindBy(id = "companyName")
    private WebElement companyNameField;

    @FindBy(id = "contactPerson")
    private WebElement contactPersonField;

    @FindBy(id = "email")
    private WebElement emailField;

    @FindBy(id = "phone")
    private WebElement phoneField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(css = "button[type='submit']")
    private WebElement submitButton;

    @FindBy(css = ".alert-success")
    private WebElement successMessage;

    @FindBy(css = ".alert-error")
    private WebElement errorMessage;

    @FindBy(linkText = "Login here")
    private WebElement loginHereLink;

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void enterCompanyName(String companyName) {
        sendKeys(companyNameField, companyName);
    }

    public void enterContactPerson(String contactPerson) {
        sendKeys(contactPersonField, contactPerson);
    }

    public void enterEmail(String email) {
        sendKeys(emailField, email);
    }

    public void enterPhone(String phone) {
        sendKeys(phoneField, phone);
    }

    public void enterPassword(String password) {
        sendKeys(passwordField, password);
    }

    public void clickSubmit() {
        click(submitButton);
    }

    public void registerUser(String companyName, String contactPerson, String email, 
                            String phone, String password) {
        enterCompanyName(companyName);
        enterContactPerson(contactPerson);
        enterEmail(email);
        enterPhone(phone);
        enterPassword(password);
        clickSubmit();
    }

    public boolean isSuccessMessageDisplayed() {
        return isDisplayed(successMessage);
    }

    public boolean isErrorMessageDisplayed() {
        return isDisplayed(errorMessage);
    }

    public String getErrorMessage() {
        return isErrorMessageDisplayed() ? getText(errorMessage) : "";
    }

    public void clickLoginHere() {
        click(loginHereLink);
    }
}

