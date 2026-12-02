package com.swaglabs.pages;

import com.swaglabs.utils.ElementUtils;
import org.openqa.selenium.WebDriver;

public class BasePage {
    protected WebDriver driver;
    protected ElementUtils utils;

    public BasePage(WebDriver driver, int timeoutInSeconds) {
        this.driver = driver;
        this.utils = new ElementUtils(driver, timeoutInSeconds);
    }
}
