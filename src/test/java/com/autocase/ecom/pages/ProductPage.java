package com.autocase.ecom.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {

    private final By title = By.cssSelector("h1, h2, .product-title, .card-title");
    private final By addToCart = By.xpath(
            "//button[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'add')]"
                    + " | //button[contains(., 'Cart')] | //a[contains(., 'Add')]"
    );

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public boolean isDisplayed() {
        String url = currentUrl().toLowerCase();
        return url.contains("product") || !findAll(title).isEmpty();
    }

    public void addToCart() {
        waitVisible(addToCart).click();
    }
}
