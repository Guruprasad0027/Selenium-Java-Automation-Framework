package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.pages.InventoryPage;
import com.automation.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @Test(description = "Valid user can log in and see the Products page")
    public void validLoginShowsProductsPage() {
        InventoryPage inventory = loginPage.loginAs(ConfigReader.get("standard.user"), ConfigReader.get("password"));
        Assert.assertEquals(inventory.getTitle(), "Products");
    }

    @Test(description = "Wrong password shows an error message")
    public void invalidPasswordShowsError() {
        loginPage.enterCredentials(ConfigReader.get("standard.user"), "wrong_password");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Username and password do not match"));
    }

    @Test(description = "Locked out user cannot log in")
    public void lockedOutUserIsBlocked() {
        loginPage.enterCredentials(ConfigReader.get("locked.user"), ConfigReader.get("password"));
        Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"));
    }

    @Test(description = "Empty username shows a validation error")
    public void emptyUsernameShowsError() {
        loginPage.enterCredentials("", ConfigReader.get("password"));
        Assert.assertTrue(loginPage.getErrorMessage().contains("Username is required"));
    }

    @Test(description = "Empty password shows a validation error")
    public void emptyPasswordShowsError() {
        loginPage.enterCredentials(ConfigReader.get("standard.user"), "");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Password is required"));
    }

    @Test(description = "Logged in user can log out")
    public void logoutReturnsToLoginPage() {
        InventoryPage inventory = loginPage.loginAs(ConfigReader.get("standard.user"), ConfigReader.get("password"));
        Assert.assertTrue(inventory.logout().isLoginButtonDisplayed());
    }
}
