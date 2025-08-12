package com.flipkart.pageobjects;

import com.flipkart.actiondriver.Action;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static com.flipkart.base.BaseClass.webDriver;

public class SearchResultPage {

    @FindBy(xpath = "//span[contains(text(),'results for')]")
    WebElement searchResultHeader;

    @FindBy(xpath = "//*[contains(@class,'cPHDOP') and contains(@class,'col-12-12')]")
    List<WebElement> productResultsItem;

    @FindBy(css = ".viJOii")
    WebElement sortBy;

    @FindBy(css =".Nx9bqj CxhGGd")
    WebElement productPrice;

    @FindBy(css="._0BvurA")
    WebElement sidBar;

    @FindBy(xpath = "(//a[@class='CGtC98'])[1]")
    WebElement firstProductLink;

    public SearchResultPage() {
        PageFactory.initElements(webDriver, this);
    }

    public boolean isSortTextVisible(){
        return sortBy.isDisplayed();
    }

    public boolean validateSearchResultHeader() {
        return Action.isDisplayed(webDriver, searchResultHeader);
    }

    public boolean isSideBarVisible(){
        return sidBar.isDisplayed();
    }

    public boolean isProductDisplayed(String productName) {
        for (WebElement product : productResultsItem) {
            String title = product.getText();
            if (title.toLowerCase().contains(productName.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    public ProductPage clickFirstProduct() {
        WebDriverWait wait = new WebDriverWait(webDriver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(firstProductLink));

        ((JavascriptExecutor) webDriver).executeScript("arguments[0].click();", firstProductLink);

        String parentWindow = webDriver.getWindowHandle();
        for (String win : webDriver.getWindowHandles()) {
            if (!win.equals(parentWindow)) {
                webDriver.switchTo().window(win);
                break;
            }
        }

        return new ProductPage();
    }


}
