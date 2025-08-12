package com.flipkart.testcases;

import com.flipkart.base.BaseClass;
import com.flipkart.pageobjects.AddToCartPage;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AddToCartPageTest extends BaseClass {
    AddToCartPage addToCartPage;

    @BeforeMethod
    public void setup(){
        newConfig();
        launchApp();
    }

    @AfterMethod
    public void tearDown() {
        webDriver.quit();
    }

    @Test
    public void verifyProductTitleIsCorrect() {
        String expectedTitle = "Apple iPhone 15 (128 GB)"; // Example
        String actualTitle = addToCartPage.getProductTitleText();
        Assert.assertEquals(actualTitle, expectedTitle, "Product title does not match!");
    }
    @Test
    public void verifyProductPriceIsCorrect() {
        String expectedPrice = "₹79,999"; // Example
        String actualPrice = addToCartPage.getProductPriceText();
        Assert.assertEquals(actualPrice, expectedPrice, "Product price does not match!");
    }

    @Test
    public void verifyRemoveButtonIsDisplayed() {
        Assert.assertTrue(addToCartPage.isRemoveBtnDisplayed(), "Remove button is not visible!");
    }

    @Test
    public void verifyPlaceOrderButtonIsDisplayed() {
        Assert.assertTrue(addToCartPage.isPlaceOrderBtnDisplayed(), "Place Order button is not visible!");
    }

}
