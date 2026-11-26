package com.autocase.ecom.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    private final By cartRoot = By.cssSelector(".cart, #cart, .container");
    private final By cartItems = By.cssSelector(
            ".cart-item, .card, tr, [class*='cart'] .row > div, .list-group-item"
    );
    private final By emptyHint = By.xpath(
            "//*[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'empty')"
                    + " or contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'no item')]"
    );

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isDisplayed() {
        return currentUrl().toLowerCase().contains("cart") || !findAll(cartRoot).isEmpty();
    }

    public boolean hasItems() {
        if (!findAll(emptyHint).isEmpty() && findAll(cartItems).size() <= 1) {
            return false;
        }
        return findAll(cartItems).size() >= 1;
    }
}
