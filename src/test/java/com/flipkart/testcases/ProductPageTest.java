package com.flipkart.testcases;

import com.flipkart.base.BaseClass;
import com.flipkart.pageobjects.IndexPage;
import com.flipkart.pageobjects.ProductPage;
import com.flipkart.pageobjects.SearchResultPage;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductPageTest extends BaseClass {
    ProductPage productPage;

    @BeforeMethod
    public void setup() throws Throwable {
        newConfig();
        launchApp();

        IndexPage indexPage = new IndexPage();
        indexPage.searchForProduct("laptop");

        SearchResultPage searchResultPage = new SearchResultPage();
        productPage = searchResultPage.clickFirstProduct();
    }

//    @AfterMethod
//    public void tearDown() {
//        webDriver.quit();
//    }

//    @Test
//    public void verifyAddToCartButtonDisplayed() {
//
//        // Switch to product tab
//        for (String handle : webDriver.getWindowHandles()) {
//            webDriver.switchTo().window(handle);
//        }
//
//        // Scroll to make sure it's loaded
//        ((JavascriptExecutor) webDriver).executeScript("arguments[0].scrollIntoView(true);", productPage.getAddToCartBtn());
//
//        Assert.assertTrue(productPage.isAddToCartButtonDisplayed(), "Add to Cart button is not visible!"); }
//
//    @Test
//    public void verifyBuyNowButtonDisplayed() {
//        Assert.assertTrue(productPage.isBuyNowButtonDisplayed(), "Buy Now button is not visible!");
//    }

    @Test
    public void verifyingHeadingContainsProduct() {
        String title = productPage.productTitle().toLowerCase();
        System.out.println(title);
        Assert.assertTrue(title.contains("laptop"));
    }

    @Test
    public void verifyingPrice(){
        Assert.assertTrue(productPage.getProductPrice().startsWith("₹"));
    }

}
