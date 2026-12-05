package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open(String url) {
        driver.get(url);
        return this;
    }

    public InventoryPage loginAs(String username, String password) {
        enterCredentials(username, password);
        return new InventoryPage(driver);
    }

    public LoginPage enterCredentials(String username, String password) {
        if (!username.isEmpty()) {
            type(usernameField, username);
        }
        if (!password.isEmpty()) {
            type(passwordField, password);
        }
        click(loginButton);
        return this;
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isLoginButtonDisplayed() {
        return isDisplayed(loginButton);
    }
}
