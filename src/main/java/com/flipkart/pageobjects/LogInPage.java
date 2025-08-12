package com.flipkart.pageobjects;

import com.flipkart.actiondriver.Action;
import com.flipkart.base.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class LogInPage extends BaseClass {
    @FindBy(xpath = "//input[contains(@class,'r4vIwl')]")
    WebElement emailNo;

    @FindBy(xpath = "//button[text()='Request OTP']")
    WebElement requestOTP;

    @FindBy(xpath = "//a[text()='New to Flipkart? Create an account']")
    WebElement createAccount;

    @FindBy(xpath = "//input[@maxlength='1' and @autocomplete='off']")
    WebElement EnteringOTP;

    @FindBy(xpath = "//a[text()='Terms of Use']")
    WebElement termsOfUseLink;

    @FindBy(xpath = "//button[normalize-space()='Verify']")
    WebElement verifyBtn;


    public LogInPage(){
        PageFactory.initElements(webDriver, this);
    }

    public boolean isMobileNumberFieldDisplayed() {
        return Action.isDisplayed(webDriver, emailNo);
    }

    public IndexPage login(String email, Integer otp){
        Action.type(emailNo, email);
        Action.click(webDriver,requestOTP);
        Action.click(webDriver,verifyBtn);
        return new IndexPage();
    }

    public boolean isRequestOTPButtonEnabled() {
        return Action.isDisplayed(webDriver, requestOTP);
    }

    public boolean isCreateAccountLinkDisplayed() {
        return Action.isDisplayed(webDriver, createAccount);
    }

    public boolean isTermsOfUseLinkDisplayed() {
        return Action.isDisplayed(webDriver, termsOfUseLink);
    }


}
