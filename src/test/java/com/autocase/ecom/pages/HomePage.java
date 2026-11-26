package com.autocase.ecom.pages;

import com.autocase.ecom.utils.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class HomePage extends BasePage {

    private final By productCards = By.cssSelector(
            ".card, .product-card, [class*='product'], .container .row > div"
    );
    private final By productLinks = By.cssSelector("a[href*='/product'], a[href*='product']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        driver.get(Config.baseUrl());
        return this;
    }

    public boolean hasProductListings() {
        return !findAll(productCards).isEmpty() || !findAll(productLinks).isEmpty();
    }

    public void openFirstProduct() {
        List<WebElement> links = findAll(productLinks);
        if (!links.isEmpty()) {
            links.get(0).click();
            return;
        }
        List<WebElement> cards = findAll(productCards);
        if (!cards.isEmpty()) {
            cards.get(0).click();
            return;
        }
        throw new IllegalStateException("No product cards/links found on home page");
    }
}
