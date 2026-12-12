package com.swaglabs.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    private final By checkoutButton = By.id("checkout");
    private static final Logger logger = LogManager.getLogger(CartPage.class);

    public CartPage(WebDriver driver, int timeoutInSeconds) {
        super(driver, timeoutInSeconds);
    }

    public boolean isProductInCart(String productName) {
        By dynamicXpath = By.xpath("//div[@class='inventory_item_name' and text()='" + productName + "']");
        try {
            utils.waitForVisibility(dynamicXpath);
            return true;
        } catch (TimeoutException | NoSuchElementException e) {
            logger.warn("Unable to locate : " + productName, e);
            return false;

        }

    }

    public void clickCheckout() {
        utils.click(checkoutButton);
    }

}
