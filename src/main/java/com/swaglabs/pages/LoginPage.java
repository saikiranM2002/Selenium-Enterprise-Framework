package com.swaglabs.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorBanner = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver, int timeoutInSeconds) {
        super(driver, timeoutInSeconds);
    }


    public void login(String username, String password) {
        utils.type(usernameInput, username);
        utils.type(passwordInput, password);
        utils.click(loginButton);
    }

    public String getErrorMessage() {
        return utils.getText(errorBanner);
    }
}
