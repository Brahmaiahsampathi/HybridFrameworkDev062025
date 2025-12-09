package com.qa.opencart.pages;

import com.qa.opencart.utilities.TimeUtils;
import com.qa.opencart.utilities.WebDriverUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ResultsPage extends WebDriverUtils {
    public ResultsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver,this);
    }
    @FindBy(css ="div[id='content'] h1")
    private WebElement searchResultsHeader;
    @FindBy(xpath ="//*[@id='product-search']/ul/li[2]/a")
    private WebElement searchBreadCrumb;
    @FindBy(css="div[class*='product-layout product-grid']")
    private List<WebElement> searchProductList;
    @FindBy(xpath ="//span[normalize-space()='My Account']")
    private WebElement myAccountMenu;
    @FindBy(xpath ="//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='My Account']")
    private WebElement myAccountOption;
    @FindBy(xpath ="//i[@class='fa fa-home']")
    private WebElement homeIcon;

    public String getResultsPageTitle(){
        return getTitle();
    }
    public void clickMyAccountMenu(){
        try{
            click(myAccountMenu);
            click(myAccountOption);
        } catch (NoSuchElementException | InterruptedException ex) {
            ex.printStackTrace();
        }
    }
    public boolean isSearchResultsHeaderExists(){
        return searchResultsHeader.isDisplayed();
    }
    public boolean isSearchResultBreadCrumbExists(){
        return searchBreadCrumb.isDisplayed();
    }
    public void selectProduct(String productName){
        try{
            click(getElement(By.linkText(productName)));
            TimeUtils.smallWait();
        } catch (NoSuchElementException | InterruptedException ex) {
            ex.printStackTrace();
        }
    }
    public void navigateToHomePage() throws InterruptedException {
        try{
            click(homeIcon);
        }
        catch (NoSuchElementException ex){
            ex.printStackTrace();
        }
    }
    public int getProductListSize(){
        return searchProductList.size();
    }

}

