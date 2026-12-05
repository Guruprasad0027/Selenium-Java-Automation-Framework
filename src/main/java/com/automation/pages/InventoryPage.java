package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
import java.util.stream.Collectors;

public class InventoryPage extends BasePage {

    private final By pageTitle = By.className("title");
    private final By items = By.className("inventory_item");
    private final By itemNames = By.className("inventory_item_name");
    private final By itemPrices = By.className("inventory_item_price");
    private final By addButtons = By.cssSelector("button[id^='add-to-cart']");
    private final By removeButtons = By.cssSelector("button[id^='remove']");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By cartLink = By.className("shopping_cart_link");
    private final By sortDropdown = By.className("product_sort_container");
    private final By menuButton = By.id("react-burger-menu-btn");
    private final By logoutLink = By.id("logout_sidebar_link");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public String getTitle() {
        return getText(pageTitle);
    }

    public int getProductCount() {
        return findAll(items).size();
    }

    public List<String> getProductNames() {
        return findAll(itemNames).stream().map(WebElement::getText).collect(Collectors.toList());
    }

    public List<Double> getProductPrices() {
        return findAll(itemPrices).stream()
                .map(e -> Double.parseDouble(e.getText().replace("$", "")))
                .collect(Collectors.toList());
    }

    public InventoryPage sortBy(String visibleText) {
        wait.until(d -> d.findElement(sortDropdown).isDisplayed());
        new Select(driver.findElement(sortDropdown)).selectByVisibleText(visibleText);
        return this;
    }

    public InventoryPage addProductsToCart(int count) {
        for (int i = 0; i < count; i++) {
            // the first "Add to cart" button disappears after click, so always click index 0
            findAll(addButtons).get(0).click();
        }
        return this;
    }

    public InventoryPage removeFirstProductFromCart() {
        findAll(removeButtons).get(0).click();
        return this;
    }

    public int getCartBadgeCount() {
        List<WebElement> badge = findAll(cartBadge);
        return badge.isEmpty() ? 0 : Integer.parseInt(badge.get(0).getText());
    }

    public CartPage openCart() {
        click(cartLink);
        return new CartPage(driver);
    }

    public LoginPage logout() {
        click(menuButton);
        click(logoutLink);
        return new LoginPage(driver);
    }
}
