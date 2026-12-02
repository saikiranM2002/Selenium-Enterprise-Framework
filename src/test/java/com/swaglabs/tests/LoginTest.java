package com.swaglabs.tests;

import com.swaglabs.pages.BasePage;
import com.swaglabs.pages.InventoryPage;
import com.swaglabs.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.swaglabs.base.BaseTest;

public class LoginTest extends BaseTest {

    @DataProvider(name = "invalidLoginData")
    public Object[][] getData() {
        return new Object[][]{
                {"locked_out_user", "secret_sauce", "Sorry, this user has been locked out."},
                {"standard_user", "wrong_pass", "Username and password do not match"},
                {"", "secret_sauce", "Username is required"}
        };
    }


    @Test
    public void verifyValidLogin() {

        LoginPage loginPage = new LoginPage(getDriver(), config.getExplicitWait());
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(getDriver(), config.getExplicitWait());
        Assert.assertEquals(inventoryPage.getPageTitle(), "Products");
    }

    @Test(dataProvider = "invalidLoginData")
    public void verifyInvalidLogin(String username, String password, String expectedError) {
        LoginPage loginPage = new LoginPage(getDriver(), config.getExplicitWait());
        loginPage.login(username, password);
        Assert.assertTrue(loginPage.getErrorMessage().contains(expectedError));
    }


}