package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.CartPage;
import com.automation.pages.CheckoutPage;
import com.automation.pages.InventoryPage;
import com.automation.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CheckoutTests extends BaseTest {

    private InventoryPage inventory;

    @BeforeMethod(alwaysRun = true)
    public void login() {
        inventory = loginPage.loginAs(ConfigReader.get("standard.user"), ConfigReader.get("password"));
    }

    @Test(description = "Product added on the Products page appears in the cart")
    public void addedProductAppearsInCart() {
        String firstProduct = inventory.getProductNames().get(0);
        CartPage cart = inventory.addProductsToCart(1).openCart();
        Assert.assertEquals(cart.getCartItemCount(), 1);
        Assert.assertEquals(cart.getCartItemNames().get(0), firstProduct);
    }

    @Test(description = "Complete end-to-end purchase")
    public void completeOrderEndToEnd() {
        CheckoutPage checkout = inventory.addProductsToCart(2)
                .openCart()
                .proceedToCheckout()
                .fillDetails("John", "Doe", "12345");
        Assert.assertTrue(checkout.getTotalText().startsWith("Total:"));
        checkout.finishOrder();
        Assert.assertEquals(checkout.getConfirmationMessage(), "Thank you for your order!");
    }

    @Test(description = "Checkout without first name shows an error")
    public void missingFirstNameShowsError() {
        CheckoutPage checkout = inventory.addProductsToCart(1)
                .openCart()
                .proceedToCheckout()
                .fillDetails("", "Doe", "12345");
        Assert.assertTrue(checkout.getErrorMessage().contains("First Name is required"));
    }

    @Test(description = "Checkout without postal code shows an error")
    public void missingPostalCodeShowsError() {
        CheckoutPage checkout = inventory.addProductsToCart(1)
                .openCart()
                .proceedToCheckout()
                .fillDetails("John", "Doe", "");
        Assert.assertTrue(checkout.getErrorMessage().contains("Postal Code is required"));
    }
}
