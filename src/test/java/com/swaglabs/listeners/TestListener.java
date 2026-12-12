package com.swaglabs.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.swaglabs.base.BaseTest;
import com.swaglabs.utils.ExtentManager;
import com.swaglabs.utils.ScreenshotUtils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
    private static final ExtentReports extent = ExtentManager.getInstance();
    private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    private static final Logger logger = LogManager.getLogger(TestListener.class);

    @Override
    public void onTestStart(ITestResult result) {
        String methodName = result.getMethod().getMethodName();
        test.set(extent.createTest(methodName));
        logger.info("Test STARTED: {}", methodName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        logger.info("Test PASSED: {}", result.getMethod().getMethodName());
        test.remove();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        if (test.get() != null) {
            test.get().skip(result.getThrowable());
        }
        logger.warn("Test SKIPPED: {}", result.getMethod().getMethodName(), result.getThrowable());
        test.remove();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        try {
            test.get().fail(result.getThrowable());
            logger.error("Test FAILED: {}", result.getMethod().getMethodName(), result.getThrowable());
            WebDriver driver = ((BaseTest) result.getInstance()).getDriver();
            String screenshotPath = ScreenshotUtils.captureScreenshot(driver, result.getMethod().getMethodName());
            if (screenshotPath != null) {
                test.get().addScreenCaptureFromPath(screenshotPath);
            }
        } finally {
            test.remove();
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        logger.info("Test Suite Execution Finished");
        extent.flush();
    }

}
