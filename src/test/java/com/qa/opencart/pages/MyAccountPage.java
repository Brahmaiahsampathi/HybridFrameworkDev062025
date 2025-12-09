package com.qa.opencart.pages;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.opencart.utilities.Constants;
import com.qa.opencart.utilities.WebDriverUtils;
import org.apache.xmlbeans.impl.xb.xsdschema.FieldDocument;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class MyAccountPage extends WebDriverUtils {


    public MyAccountPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//a[@title='My Account']")
    private WebElement myAccountMenulink;

    @FindBy(xpath = "//input[@name='search']")
    private WebElement searchEditBox;

    @FindBy(xpath = "//button[@class='btn btn-default btn-lg']")
    private WebElement searchTorchIcon;

    @FindBy(xpath = "//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Logout']")
    private WebElement logoutLink;

    @FindBy(xpath = "//div[@id='account-account']//ul[@class='breadcrumb']/li[1]/a[1]")
    private WebElement accountBreadCrumb;

    @FindBy(css = "#content>h2")
    private List<WebElement> myAccountContentList;

    @FindBy(xpath = "//div[@id='top-links'] /ul/li[2]/ul/li/a")
    private List<WebElement> myAccountDropdownList;

    @FindBy(xpath = "//i[@class='fa fa-home']")
    private WebElement homeIcon;

    @FindBy(xpath = "//a[normalize-space()='Account']")
    //@FindBy(xpath = "//*[@id='account-account']/ul/li[2]/a[normalize-space()='Account']")
    private WebElement myAccountBreadcrumb;

    public String getMyAccountPageTitle(){
        return getTitle();
    }

    public String getMyAccountPageUrl(){
        return waitForUrlContains(Constants.MY_ACCOUNT_PAGE_FRACTION_URL);
    }

    public void clickMyAccountMenu(){
        try {
            ChainTestListener.log("click on the my account menu link");
            click(myAccountMenulink);
        }
        catch (NoSuchElementException | InterruptedException ex){
            ChainTestListener.log("Unable to click on my Account menu link");
            ex.printStackTrace();
        }
    }

    public boolean isLogoutExists(){
        clickMyAccountMenu();
        return logoutLink.isDisplayed();
    }

    public boolean isMyAccountBreadCrumbExists(){
        return accountBreadCrumb.isDisplayed();
    }

    public void clickOnLogoutLink(){
        try {
            if (isLogoutExists()){
                ChainTestListener.log("click on the logout button");
                click(logoutLink);
            }
        }catch (NoSuchElementException |InterruptedException ex){
            ChainTestListener.log("Unable to click on the logout link");
            ex.printStackTrace();
        }
    }

    public void naviageToHomePage() throws InterruptedException{
        try {
            ChainTestListener.log("click on the home icon in the bread crumb");
            click(myAccountMenulink);
        }
        catch (NoSuchElementException ex){
            ChainTestListener.log("unable to click on home icon");
        }
    }

    public List<String> getMyAccountMenuOptionList() {
        List<String> myAccountMenuOptionsTextList = new ArrayList<>();

        try {
            clickMyAccountMenu();   // Open dropdown first

            for (WebElement option : myAccountDropdownList) {   // iterate WebElements
                String text = option.getText();             // extract text
                myAccountMenuOptionsTextList.add(text);            // store in List<String>
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return myAccountMenuOptionsTextList;
    }

    public List<String> getMyAccountHeaderOptionsList() {

        List<String> myAccountHeaderOptionsTextList = new ArrayList<>();

        try {
            clickMyAccountMenu();   // open header menu first

            for (WebElement option : myAccountContentList) {   // iterate WebElements
                String text = option.getText().trim();        // extract text
                myAccountHeaderOptionsTextList.add(text);     // add to result list
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return myAccountHeaderOptionsTextList;

}
    public ResultsPage doProductSearch(String productName) throws InterruptedException {

        ChainTestListener.log("Search the product name:"+productName);
        try {
            ChainTestListener.log("type the product name in the search field");
            type(searchEditBox,productName);
            ChainTestListener.log("click on searchTorchicon");
            click(searchTorchIcon);
        }catch (InterruptedException e){
            throw new RuntimeException(e);
        }
        return new ResultsPage(driver);
    }
    public void pressEscapeKey(){
        Actions act = new Actions(driver);
        act.sendKeys(Keys.ESCAPE).perform();

    }

}
