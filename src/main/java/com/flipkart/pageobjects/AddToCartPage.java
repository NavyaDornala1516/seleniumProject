package com.flipkart.pageobjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

import static com.flipkart.base.BaseClass.webDriver;

public class AddToCartPage {

    @FindBy(className = "T2CNXf QqLTQ-")
    WebElement productTitle;

    @FindBy(xpath = "//img[contains(@class,'_396cs4')]")
    List<WebElement> productImages;

    @FindBy(css = "_1Y9Lgu")
    WebElement productPrice;

    @FindBy(xpath = "//img[@class='_396cs4 _3exPp9']")
    WebElement placeOrderBtn;

    @FindBy(xpath = "//a[contains(@class, 'product-name-class')] ")
    WebElement removeBtn;

    public AddToCartPage(){
        PageFactory.initElements(webDriver, this);
    }

    public String getProductTitleText() {
        return productTitle.getText().trim();
    }

    public String getProductPriceText() {
        return productPrice.getText().trim();
    }

    public boolean isRemoveBtnDisplayed(){
        return removeBtn.isDisplayed();
    }

    public boolean isPlaceOrderBtnDisplayed(){
        return placeOrderBtn.isDisplayed();
    }

}