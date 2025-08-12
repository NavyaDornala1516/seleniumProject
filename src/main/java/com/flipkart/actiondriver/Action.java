package com.flipkart.actiondriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;


public class Action {
    private static final Logger log= LoggerFactory.getLogger(Action.class);

    public static void click(WebDriver driver, WebElement element) {
        log.debug("waiting to click on element: {}",element);
        waitForElementClickable(driver, element, 10);
        element.click();
        log.info("clicked on element:{}",element);
    }

    public static void type(WebElement element, String text) {
        if (element != null) {
            log.debug("Typing '{}' into element: {}", text, element);
            element.clear();
            element.sendKeys(text);
            log.info("Sent keys '{}' to element: {}", text, element);
        } else {
            log.error("Cannot type into a null WebElement");
        }  }


    public static boolean isDisplayed(WebDriver webDriver,WebElement element) {
        boolean displayed = false;
        try {
            displayed =  element.isDisplayed();
            log.debug("element displayed: {}",displayed);
        } catch (Exception e) {
            log.error("Element is not displayed",e);
        }
        return displayed;
    }


    public static void implicitWait(WebDriver driver, int timeInSeconds) {
        log.info("Setting implicit wait to {} seconds", timeInSeconds);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeInSeconds));
    }


    public static void pageLoadTimeOut(WebDriver driver, int timeInSeconds) {
        log.info("Setting page load timeout to {} seconds", timeInSeconds);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(timeInSeconds));
    }


    public static void waitForElementClickable(WebDriver driver, WebElement element, int timeoutInSeconds) {
        log.debug("Waiting up to {} seconds for element to be clickable: {}", timeoutInSeconds, element);
        new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds))
                .until(ExpectedConditions.elementToBeClickable(element));
        log.debug("Element is now clickable: {}", element);
    }

    public static void waitForVisibility(WebDriver driver, WebElement element, int timeoutInSeconds) {
        log.debug("Waiting up to {} seconds for visibility of element: {}", timeoutInSeconds, element);
        new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds))
                .until(ExpectedConditions.visibilityOf(element));
        log.debug("Element is now visible: {}", element);
    }

    public static void selectByVisibleText(WebElement element, String visibleText) {
        log.debug("Selecting '{}' from dropdown: {}", visibleText, element);
        Select dropdown = new Select(element);
        dropdown.selectByVisibleText(visibleText);
        log.info("Selected '{}' from dropdown: {}", visibleText, element);
    }

    public static boolean isClickable(WebDriver driver, WebElement element) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(element));
            return true;
        } catch (Exception e) {
            return false;
        }
    }


}
