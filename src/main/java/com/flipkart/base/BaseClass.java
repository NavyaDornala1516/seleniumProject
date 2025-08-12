package com.flipkart.base;

import com.flipkart.actiondriver.Action;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.BeforeSuite;
import org.w3c.dom.DOMConfiguration;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.rmi.RemoteException;
import java.security.Provider;
import java.util.Properties;


public class BaseClass {

    public static Properties properties;
    public static WebDriver webDriver;


    public void newConfig() {

        try {
            properties = new Properties();
            FileInputStream ip = new FileInputStream(System.getProperty("user.dir") + File.separator + "configuration" + File.separator + "config.properties");
            properties.load(ip);
        } catch (IOException e) {
            System.out.println("error");
        }
    }

    public static void launchApp() {
        if (properties == null) {
            throw new IllegalStateException("Properties not initialized. Call newConfig() first.");
        }

        String browserName = properties.getProperty("browser");

        if (browserName.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--disable-gpu");
            options.addArguments("--remote-allow-origins=*");
            webDriver = new ChromeDriver(options);
            webDriver.manage().window().maximize();
        } else if (browserName.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            webDriver = new FirefoxDriver();
        } else if (browserName.equalsIgnoreCase("ie")) {
            WebDriverManager.iedriver().setup();
            webDriver = new InternetExplorerDriver();
        } else {
            throw new RuntimeException("Unsupported browser: " + browserName);
        }

        Action.implicitWait(webDriver, 60);
        Action.pageLoadTimeOut(webDriver, 30);
        webDriver.get(properties.getProperty("url"));
    }
}
