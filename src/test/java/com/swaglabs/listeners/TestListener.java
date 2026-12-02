package com.swaglabs.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.swaglabs.base.BaseTest;
import com.swaglabs.utils.ExtentManager;
import com.swaglabs.utils.ScreenshotUtils;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
    private static final ExtentReports extent = ExtentManager.getInstance();
    private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        test.set(extent.createTest(result.getMethod().getMethodName()));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        result.getMethod().getMethodName();
        test.remove();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.get().fail(result.getThrowable());
        WebDriver driver = ((BaseTest) result.getInstance()).getDriver();
        String screenshotPath = ScreenshotUtils.captureScreenshot(driver, result.getMethod().getMethodName());
        if (screenshotPath != null) {
            test.get().addScreenCaptureFromPath(screenshotPath);
        }
        test.remove();
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }

}
