package com.example.demo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.util.List;

public class AdminPage extends BasePage {

    @FindBy(id = "name")
    private WebElement productNameField;

    @FindBy(id = "description")
    private WebElement descriptionField;

    @FindBy(id = "price")
    private WebElement priceField;

    @FindBy(id = "imageUrl")
    private WebElement imageUrlField;

    @FindBy(xpath = "//button[@type='submit' and contains(text(), 'Add Product')]")
    private WebElement submitButton;

    @FindBy(css = ".alert-success")
    private WebElement successMessage;

    @FindBy(css = ".alert-error")
    private WebElement errorMessage;

    @FindBy(css = ".product-card")
    private List<WebElement> productCards;

    @FindBy(xpath = "//button[contains(text(), 'Delete Product')]")
    private List<WebElement> deleteButtons;

    @FindBy(xpath = "//a[contains(@href, '/admin/notifications')]")
    private WebElement notificationsLink;

    public AdminPage(WebDriver driver) {
        super(driver);
    }

    public void enterProductName(String name) {
        sendKeys(productNameField, name);
    }

    public void enterDescription(String description) {
        sendKeys(descriptionField, description);
    }

    public void enterPrice(String price) {
        sendKeys(priceField, price);
    }

    public void enterImageUrl(String url) {
        sendKeys(imageUrlField, url);
    }

    public void clickSubmit() {
        click(submitButton);
    }

    public void addProduct(String name, String description, String price, String imageUrl) {
        enterProductName(name);
        enterDescription(description);
        enterPrice(price);
        if (imageUrl != null && !imageUrl.isEmpty()) {
            enterImageUrl(imageUrl);
        }
        clickSubmit();
    }

    public int getProductCount() {
        return productCards.size();
    }

    public void deleteFirstProduct() {
        if (!deleteButtons.isEmpty()) {
            click(deleteButtons.get(0));
            driver.switchTo().alert().accept();
        }
    }

    public boolean isSuccessMessageDisplayed() {
        return isDisplayed(successMessage);
    }

    public boolean isErrorMessageDisplayed() {
        return isDisplayed(errorMessage);
    }

    public void clickNotifications() {
        click(notificationsLink);
    }
}

