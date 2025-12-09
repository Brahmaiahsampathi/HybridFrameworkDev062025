package com.qa.opencart.pages;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.opencart.utilities.Constants;
import com.qa.opencart.utilities.WebDriverUtils;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogoutPage extends WebDriverUtils {

    public LogoutPage(WebDriver driver){
        super(driver);
        PageFactory.initElements(driver,this);
    }
    //finding the Web elements
    @FindBy(xpath = "//h1[normalize-space()='Account Logout']")
    private WebElement accountLogoutHeader;

    @FindBy(xpath = "//p[contains(text(),'You have been logged off your account. It is now safe to leave the computer.')]")
    private WebElement logoutPageText;

    @FindBy(xpath = "//*[@id='common-success']/ul/li[3]/a")
    private WebElement logoutBreadCrumb;

    @FindBy(linkText = "Continue")
    private WebElement continueBtn;

    public String getLogoutPageTitle(){
        return getTitle();
    }

    public String getLogoutPageUrl(){
        return waitForUrlContains(Constants.LOGOUT_PAGE_FRACTION_URL);
    }

    public void clickContinueBtn(){
        try {
            ChainTestListener.log("Click on continue button");
            click(continueBtn);
        }
        catch (NoSuchElementException | InterruptedException ex){
            ChainTestListener.log("unable to click on login button");
            ex.printStackTrace();
    }
    }
    public boolean isLogoutBreadCrumbExists(){
        return logoutBreadCrumb.isDisplayed();
    }
    public boolean isAccountLogoutHeaderExists(){
        return accountLogoutHeader.isDisplayed();
    }

    public boolean isAccountLogoutMsgExits(){
        return logoutPageText.isDisplayed();
    }
}
