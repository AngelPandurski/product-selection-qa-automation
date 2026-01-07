package com.example.demo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import java.util.List;

public class ProductsPage extends BasePage {

    @FindBy(css = ".category-card")
    private List<WebElement> categoryCards;

    @FindBy(xpath = "//h3[contains(text(), 'Up to $100')]")
    private WebElement categoryUpTo100;

    @FindBy(xpath = "//h3[contains(text(), 'Up to $200')]")
    private WebElement categoryUpTo200;

    @FindBy(xpath = "//h3[contains(text(), 'Up to $300')]")
    private WebElement categoryUpTo300;

    @FindBy(xpath = "//h3[contains(text(), 'Over $300')]")
    private WebElement categoryOver300;

    @FindBy(css = ".product-card")
    private List<WebElement> productCards;

    @FindBy(css = ".product-card button")
    private List<WebElement> selectProductButtons;

    @FindBy(css = ".product-name")
    private List<WebElement> productNames;

    @FindBy(css = ".product-price")
    private List<WebElement> productPrices;

    @FindBy(css = ".empty-state")
    private WebElement emptyState;

    @FindBy(linkText = "Show All Categories")
    private WebElement showAllCategoriesLink;

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public void clickCategoryUpTo100() {
        click(categoryUpTo100);
    }

    public void clickCategoryUpTo200() {
        click(categoryUpTo200);
    }

    public void clickCategoryUpTo300() {
        click(categoryUpTo300);
    }

    public void clickCategoryOver300() {
        click(categoryOver300);
    }

    public int getProductCount() {
        return productCards.size();
    }

    public void selectFirstProduct() {
        if (!productCards.isEmpty()) {
            click(selectProductButtons.get(0));
        }
    }

    public String getFirstProductName() {
        return !productNames.isEmpty() ? getText(productNames.get(0)) : "";
    }

    public String getFirstProductPrice() {
        return !productPrices.isEmpty() ? getText(productPrices.get(0)) : "";
    }

    public boolean isEmptyStateDisplayed() {
        return isDisplayed(emptyState);
    }

    public void clickShowAllCategories() {
        if (isDisplayed(showAllCategoriesLink)) {
            click(showAllCategoriesLink);
        }
    }

    public int getCategoryCount() {
        return categoryCards.size();
    }
}

