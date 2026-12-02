package com.swaglabs.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;


import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;


public class ScreenshotUtils {
    public static String captureScreenshot(WebDriver driver, String testName){
        String currentTimestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String fileName;
        File dir = new File(System.getProperty("user.dir") + "/reports/screenshots/");
        if (!dir.exists()) {
            dir.mkdirs();
        }

        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        fileName = testName + "_" + currentTimestamp + ".png";
        File destFile = new File(dir , fileName);
        try {
            FileHandler.copy(srcFile, destFile);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
        return "screenshots/" + fileName;
    }

}
