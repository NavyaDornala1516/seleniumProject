package com.flipkart.pageobjects;

import com.flipkart.actiondriver.Action;
import com.flipkart.base.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class IndexPage extends BaseClass {

    @FindBy(xpath = "//span[text()='Login']")
    WebElement loginBtn;

    @FindBy(xpath = "//img[@title='Flipkart']")
    WebElement flipkartLogo;

    @FindBy(xpath = "//input[@name='q']")
    WebElement searchProductBox;

    @FindBy(css = "button[type='submit']")
    WebElement searchButton;

    @FindBy(xpath = "//img[@alt='Cart']")
    WebElement cartIcon;

    public IndexPage() {
        PageFactory.initElements(webDriver, this);
    }

    public LogInPage  clickOnLogIn() {
        Action.click(webDriver, loginBtn);
        return new LogInPage();
    }

    public boolean isLoginButtonDisplayed() {
        return Action.isDisplayed(webDriver, loginBtn);
    }

    public boolean isFlipkartLogoDisplayed() {
        boolean isDisplayed = Action.isDisplayed(webDriver, flipkartLogo);
        return isDisplayed;
    }


    public boolean isSearchButtonClickable() {
        return Action.isClickable(webDriver, searchButton);
    }

    public boolean isCartIconDisplayed() {
        return Action.isDisplayed(webDriver, cartIcon);
    }

    public String getCurrentURL() {
        String currentUrl = webDriver.getCurrentUrl();
        return currentUrl;
    }


    public void searchForProduct(String productName) throws Throwable {
        Action.type(searchProductBox, productName);
        Action.click(webDriver, searchButton);
    }

    public SearchResultPage searchButton() {
        Action.click(webDriver, searchButton);
        return new SearchResultPage();
    }



}
