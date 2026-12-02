package com.rajvalluru.selenium.pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class InventoryPage extends BasePage {

    private static final By TITLE = testId("title");
    private static final By CART_BADGE = testId("shopping-cart-badge");
    private static final By CART_LINK = testId("shopping-cart-link");
    private static final By SORT = testId("product-sort-container");
    private static final By PRICES = testId("inventory-item-price");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public String title() {
        return textOf(TITLE);
    }

    public InventoryPage addToCart(String productSlug) {
        click(testId("add-to-cart-" + productSlug));
        return this;
    }

    public String cartCount() {
        return textOf(CART_BADGE);
    }

    /** Sort option values: az, za, lohi, hilo. */
    public InventoryPage sortBy(String optionValue) {
        new Select(visible(SORT)).selectByValue(optionValue);
        return this;
    }

    public List<Double> prices() {
        return textsOf(PRICES).stream().map(text -> Double.parseDouble(text.replace("$", ""))).toList();
    }

    public CartPage openCart() {
        click(CART_LINK);
        return new CartPage(driver);
    }
}
