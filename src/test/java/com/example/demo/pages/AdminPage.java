package com.example.demo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.util.List;

public class AdminPage extends BasePage {

    @FindBy(xpath = "//button[contains(text(), 'Add Product')]")
    private WebElement addProductButton;

    @FindBy(id = "name")
    private WebElement productNameField;

    @FindBy(id = "description")
    private WebElement descriptionField;

    @FindBy(id = "price")
    private WebElement priceField;

    @FindBy(id = "imageUrl")
    private WebElement imageUrlField;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement submitButton;

    @FindBy(css = ".alert-success")
    private WebElement successMessage;

    @FindBy(css = ".alert-error")
    private WebElement errorMessage;

    @FindBy(css = "table tbody tr")
    private List<WebElement> productRows;

    @FindBy(xpath = "//button[contains(text(), 'Delete')]")
    private List<WebElement> deleteButtons;

    @FindBy(linkText = "Notifications")
    private WebElement notificationsLink;

    public AdminPage(WebDriver driver) {
        super(driver);
    }

    public void clickAddProduct() {
        click(addProductButton);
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
        clickAddProduct();
        enterProductName(name);
        enterDescription(description);
        enterPrice(price);
        if (imageUrl != null && !imageUrl.isEmpty()) {
            enterImageUrl(imageUrl);
        }
        clickSubmit();
    }

    public int getProductCount() {
        return productRows.size();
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

