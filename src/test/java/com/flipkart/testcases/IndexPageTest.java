package com.flipkart.testcases;

import com.flipkart.base.BaseClass;
import com.flipkart.pageobjects.IndexPage;
import org.testng.Assert;
import org.testng.annotations.*;


public class IndexPageTest extends BaseClass {
    IndexPage indexPage;

    @BeforeMethod
    public void setup(){
        newConfig();
        launchApp();
        indexPage = new IndexPage();
    }

    @AfterMethod
    public void tearDown() {
        webDriver.quit();
    }

    @Test
    public void verifyLoginBtnDisplayed(){
        boolean result = indexPage.isLoginButtonDisplayed();
        Assert.assertTrue(result);
    }

    @Test
    public void verifyLogo() {
        boolean result= indexPage.isFlipkartLogoDisplayed();
        Assert.assertTrue(result);
    }

    @Test
    public void verifySearchButtonIsClickableTest() {
        boolean isClickable = indexPage.isSearchButtonClickable();
        Assert.assertTrue(isClickable);
    }



    @Test
    public void verifyCartIcon()  {
        boolean result = indexPage.isCartIconDisplayed();
        Assert.assertTrue(result);
    }

}
