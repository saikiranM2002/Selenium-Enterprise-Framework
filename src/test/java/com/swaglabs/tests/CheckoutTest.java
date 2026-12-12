package com.swaglabs.tests;

import com.swaglabs.base.BaseTest;
import com.swaglabs.pages.CartPage;
import com.swaglabs.pages.CheckoutPage;
import com.swaglabs.pages.InventoryPage;
import com.swaglabs.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    @Test
    public void verifyEndToEndOrderPlacement() {
        String productName = "Sauce Labs Bike Light";

        LoginPage loginPage = new LoginPage(getDriver(), config.getExplicitWait());
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(getDriver(), config.getExplicitWait());
        Assert.assertEquals(inventoryPage.getPageTitle(), "Products");
        inventoryPage.addProductToCart(productName);
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "1");

        inventoryPage.goToCart();

        CartPage cartPage = new CartPage(getDriver(), config.getExplicitWait());
        Assert.assertTrue(cartPage.isProductInCart(productName),
                "Expected Product to be in Cart but not found!");

        cartPage.clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(getDriver(), config.getExplicitWait());
        checkoutPage.enterShippingDetails("Sai", "Kiran", "500086");
        checkoutPage.clickFinish();
        Assert.assertEquals(checkoutPage.getConfirmationMessage(), "Thank you for your order!");
    }
}
