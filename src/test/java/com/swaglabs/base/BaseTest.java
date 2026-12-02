package com.swaglabs.base;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import com.swaglabs.config.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    // ThreadLocal completely isolates the WebDriver for parallel execution
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    protected ConfigReader config;
    protected static final Logger logger = LogManager.getLogger(BaseTest.class);

    private ChromeOptions getChromeOptions() {
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();

        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        if(Boolean.parseBoolean(System.getProperty("headless", "false"))){
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
        }

        return options.setExperimentalOption("prefs", prefs);

    }

    @BeforeMethod
    public void setUp() {
        WebDriver localDriver;
        config = new ConfigReader();
        String browser=System.getProperty("browser", config.getBrowser());
        logger.info("Launching {} and Opening URL: {}",browser, config.getUrl());
        switch (browser.trim().toLowerCase()) {
            case "chrome":
                localDriver = new ChromeDriver(getChromeOptions());
                break;
            case "edge":
                localDriver = new EdgeDriver();
                break;
            default:
                throw new IllegalArgumentException("Browser mentioned in Config is not supported");
        }
        localDriver.manage().window().maximize();


        // Assign the initialized driver to the current thread
        driver.set(localDriver);

        getDriver().get(config.getUrl());

    }

    // Public getter to allow Page Objects and Tests to access the thread-safe driver
    public WebDriver getDriver() {
        return driver.get();
    }

    @AfterMethod
    public void tearDown() {
        logger.info("Closing the browser");
        if (getDriver() != null) {
            getDriver().quit();
            driver.remove(); // Crucial: clears the thread memory to prevent memory leaks

        }
    }
}