package com.swaglabs.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private Properties prop;

    public ConfigReader(){
        String filepath = System.getProperty("user.dir") + "/src/main/resources/config.properties";
        try(FileInputStream fis=new FileInputStream(filepath)){
            prop=new Properties();
            prop.load(fis);
        }catch (IOException e){
            throw new RuntimeException("Failed to load config.properties file.",e);
        }
    }

    public String getUrl(){
        return prop.getProperty("url");
    }
    public String getBrowser(){
        return prop.getProperty("browser");
    }
    public int getExplicitWait(){
        return Integer.parseInt(prop.getProperty("explicitWait"));
    }
}
