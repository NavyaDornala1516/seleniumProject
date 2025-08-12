package com.flipkart.testcases;

import com.flipkart.base.BaseClass;
import com.flipkart.pageobjects.IndexPage;
import com.flipkart.pageobjects.LogInPage;
import org.testng.Assert;
import org.testng.annotations.*;

public class LogInPageTest extends BaseClass{
    LogInPage loginPage;
    IndexPage indexPage;

    @BeforeMethod
    public void setup(){
        newConfig();
        launchApp();
        indexPage = new IndexPage();
        loginPage = new LogInPage();
    }

    @BeforeMethod
    public void goToLoginPage() {
        loginPage = indexPage.clickOnLogIn();
    }

    @AfterClass
    public void tearDown() {
        webDriver.quit();
    }

    @Test
    public void verifyMobileNumberFieldIsVisible() {
        Assert.assertTrue(loginPage.isMobileNumberFieldDisplayed(), "Mobile number input field is not visible!");
    }

    @Test
    public void verifyRequestOTPButtonIsEnabled() {
        Assert.assertTrue(loginPage.isRequestOTPButtonEnabled(), "Request OTP button is disabled!");
    }

    @Test
    public void verifyCreateAccountLink() {
        Assert.assertTrue(loginPage.isCreateAccountLinkDisplayed(), "Create Account link is not visible!");
    }

    @Test
    public void verifyTermsOfUseLink() {
        Assert.assertTrue(loginPage.isTermsOfUseLinkDisplayed(), "Terms of Use link is not visible!");
    }

}
