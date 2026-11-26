package com.autocase.ecom.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NavbarPage extends BasePage {

    private final By nav = By.cssSelector("nav, .navbar, header");
    private final By cartLink = By.cssSelector("a[href*='cart'], a[href='/cart']");
    private final By homeLink = By.cssSelector("a[href='/'], a[href*='home'], .navbar-brand");

    public NavbarPage(WebDriver driver) {
        super(driver);
    }

    public boolean isDisplayed() {
        return !findAll(nav).isEmpty() || !findAll(homeLink).isEmpty();
    }

    public void goToCart() {
        if (!findAll(cartLink).isEmpty()) {
            waitVisible(cartLink).click();
        } else {
            driver.get(driver.getCurrentUrl().replaceAll("/$", "") + "/cart");
        }
    }

    public void goHome() {
        if (!findAll(homeLink).isEmpty()) {
            findAll(homeLink).get(0).click();
        } else {
            driver.get(driver.getCurrentUrl().split("/")[0] + "//" + driver.getCurrentUrl().split("/")[2] + "/");
        }
    }
}
