package com.swaglabs.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage extends BasePage {

    private final By pageTitle = By.cssSelector(".title");
    private final By cartBadge = By.cssSelector(".shopping_cart_badge");
    private final By cartLink = By.cssSelector(".shopping_cart_link");

    public InventoryPage(WebDriver driver, int timeoutInSeconds) {
        super(driver, timeoutInSeconds);
    }

    public String getPageTitle() {
        return utils.getText(pageTitle);
    }

    public void addProductToCart(String productName) {
        By dynamicXpath = By
                .xpath("//div[text()='".concat(productName)
                        .concat("']//ancestor::div[@class='inventory_item']//button"));
        utils.click(dynamicXpath);
    }

    public String getCartBadgeCount() {
        return utils.getText(cartBadge);
    }

    public void goToCart() {
        utils.click(cartLink);
    }
}
