package com.swaglabs.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {

    private final By firstName = By.id("first-name");
    private final By lastName = By.id("last-name");
    private final By postalCode = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By finishButton = By.id("finish");
    private final By confirmationHeader = By.cssSelector(".complete-header");

    public CheckoutPage(WebDriver driver, int timeoutInSeconds) {
        super(driver, timeoutInSeconds);
    }

    public void enterShippingDetails(String firstName, String lastName, String postalCode) {
        utils.type(this.firstName, firstName);
        utils.type(this.lastName, lastName);
        utils.type(this.postalCode, postalCode);
        utils.click(continueButton);
    }

    public void clickFinish() {
        utils.click(finishButton);
    }

    public String getConfirmationMessage() {
        return utils.getText(confirmationHeader);
    }
}
