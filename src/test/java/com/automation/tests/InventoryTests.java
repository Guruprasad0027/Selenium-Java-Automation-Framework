package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.InventoryPage;
import com.automation.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class InventoryTests extends BaseTest {

    private InventoryPage inventory;

    @BeforeMethod(alwaysRun = true)
    public void login() {
        inventory = loginPage.loginAs(ConfigReader.get("standard.user"), ConfigReader.get("password"));
    }

    @Test(description = "Inventory shows all 6 products")
    public void sixProductsAreDisplayed() {
        Assert.assertEquals(inventory.getProductCount(), 6);
    }

    @Test(description = "Sort by price low to high")
    public void sortByPriceLowToHigh() {
        inventory.sortBy("Price (low to high)");
        List<Double> actual = inventory.getProductPrices();
        List<Double> expected = new ArrayList<>(actual);
        Collections.sort(expected);
        Assert.assertEquals(actual, expected);
    }

    @Test(description = "Sort by name Z to A")
    public void sortByNameZToA() {
        inventory.sortBy("Name (Z to A)");
        List<String> actual = inventory.getProductNames();
        List<String> expected = new ArrayList<>(actual);
        expected.sort(Comparator.reverseOrder());
        Assert.assertEquals(actual, expected);
    }

    @Test(description = "Adding one product updates the cart badge to 1")
    public void addOneProductUpdatesBadge() {
        inventory.addProductsToCart(1);
        Assert.assertEquals(inventory.getCartBadgeCount(), 1);
    }

    @Test(description = "Adding three products updates the cart badge to 3")
    public void addThreeProductsUpdatesBadge() {
        inventory.addProductsToCart(3);
        Assert.assertEquals(inventory.getCartBadgeCount(), 3);
    }

    @Test(description = "Removing a product decreases the cart badge")
    public void removeProductUpdatesBadge() {
        inventory.addProductsToCart(2).removeFirstProductFromCart();
        Assert.assertEquals(inventory.getCartBadgeCount(), 1);
    }
}
