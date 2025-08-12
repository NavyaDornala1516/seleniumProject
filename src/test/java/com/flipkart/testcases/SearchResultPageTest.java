package com.flipkart.testcases;

import com.flipkart.base.BaseClass;
import com.flipkart.pageobjects.IndexPage;
import com.flipkart.pageobjects.SearchResultPage;
import org.testng.Assert;
import org.testng.annotations.*;

import java.util.Objects;

public class SearchResultPageTest extends BaseClass{
    IndexPage indexPage = new IndexPage();
    SearchResultPage searchResultPage;

    @BeforeMethod
    public void setup() throws Throwable {
        newConfig();
        launchApp();
        indexPage = new IndexPage();
        indexPage.searchForProduct("laptop");

    }

    @AfterMethod
    public void tearDown() throws InterruptedException {
        Thread.sleep(2000);  // wait 3 seconds before closing the browser after all tests
        webDriver.quit();
    }

    @Test
    public void testValidProductSearch() throws Throwable {

        Thread.sleep(1000);
        searchResultPage = new SearchResultPage();
        Assert.assertTrue(searchResultPage.isProductDisplayed("laptop"));
        Thread.sleep(1000);
    }

    @Test
    public void verifySearchResultHeaderTest() throws Throwable {
        Thread.sleep(1000);
        searchResultPage = new SearchResultPage();
        Assert.assertTrue(searchResultPage.validateSearchResultHeader());
        Thread.sleep(1000);
    }


    @Test
    public void verifySortTextVisible() throws Throwable {
        Thread.sleep(1000);
        searchResultPage = new SearchResultPage();
        Assert.assertTrue(searchResultPage.isSortTextVisible());
        Thread.sleep(1000);
    }

    @Test
    public void verifySidebarVisible() throws Throwable {
        Thread.sleep(1000);
        searchResultPage = new SearchResultPage();
        Assert.assertTrue(searchResultPage.isSideBarVisible());
        Thread.sleep(1000);
    }

}
