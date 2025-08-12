package com.flipkart.pageobjects;

import com.flipkart.actiondriver.Action;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


import java.time.Duration;

import static com.flipkart.base.BaseClass.webDriver;
import static java.lang.String.*;

public class ProductPage {
    private static final Logger log = LoggerFactory.getLogger(ProductPage.class);


    @FindBy(css = ".QqFHMw vslbG+ _3Yl67G _7Pd1Fp")
    WebElement buyNowBtn;

    @FindBy(css = ".VU-ZEz")
    WebElement title;

    @FindBy(xpath = "//div[contains(@class,'Nx9bqj') and contains(@class,'CxhGGd')]")
    WebElement priceElement;

    public ProductPage() {
        PageFactory.initElements(webDriver, this);
    }

    public boolean isBuyNowButtonDisplayed() {
        return Action.isDisplayed(webDriver, buyNowBtn);
    }


    public String productTitle(){

        WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));
        WebElement titleElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".VU-ZEz")));
        return titleElement.getText().trim();
    }

    public String getProductPrice() {
        WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));
        WebElement titleElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".CxhGGd")));
        return titleElement.getText().trim();
    }



}
