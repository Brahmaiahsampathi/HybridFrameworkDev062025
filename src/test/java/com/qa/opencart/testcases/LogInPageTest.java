package com.qa.opencart.testcases;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.opencart.factory.TestBase;
import com.qa.opencart.pages.HomePage;
import com.qa.opencart.pages.LoginPage;
import com.qa.opencart.pages.PageFactoryManager;
import com.qa.opencart.pages.RegisterPage;
import com.qa.opencart.utilities.Constants;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LogInPageTest extends TestBase {
    private LoginPage loginPage;
    private HomePage homePage;
    private RegisterPage registerPage;

    @BeforeClass

    public void LogInPageSetup() throws InterruptedException {
        PageFactoryManager pageFactoryManager = new PageFactoryManager(driver);
        loginPage=pageFactoryManager.getLoginPage();
        homePage = pageFactoryManager.getHomePage();
        homePage.navigateToLogin();

    }

    @Test(description = "TC01 - Verify the Login Page Title")
    public void TC01_verifyLoginPageTitle() throws InterruptedException {
       // homePage.navigateToLogin();
        loginPage.waitForPageLoad(1000);
        ChainTestListener.log("Verify the Login Page Title");
        Assert.assertEquals(loginPage.getLoginPageTitle(), Constants.LOGIN_PAGE_TITLE, "Login page title is not matching");
    }

    @Test(description ="TC02 verify the login Bredcrumb" )
    public void TC02_verify_the_login_Bredcrumb(){
        Assert.assertTrue(loginPage.isloginBreadCrumbExists());
    }

    @Test(description ="TC03 verify the new customer Hearde exists")

    public void TC03_verify_the_new_customer_Header_exists(){
        ChainTestListener.log("TC03 verify the new customer Header exists");
        Assert.assertTrue(loginPage.isNewCustomerHeaderExists(),"unable to find new customer");
    }

    @Test(description = "TC04_verify_the_returningCustomerHeader")
    public void TC04_verify_the_returningCustomerHeader(){
        ChainTestListener.log("TC04_verify_the_returningCustomerHeader");
        Assert.assertTrue(loginPage.isReturningCustomerHeaderExists(),"Unable verify the returning customer");
    }

    @Test(description = "TC05_verify the continue button")
    public void TC05_verify_the_continue_button_() throws InterruptedException {
        ChainTestListener.log("TC05_verify the continue button");
        loginPage.clickNewCustomerContinueButton();
        Assert.assertEquals(registerPage.getRegisterPageTitle(),Constants.REGISTRATION_PAGE_TITLE);

    }

    @Test(description = "TC06_verify_the_navigateToForgotPasswordPage")
    public void TC06_verify_the_navigateToForgotPasswordPage() throws InterruptedException {
        ChainTestListener.log("TC06_verify_the_navigateToForgotPasswordPage");
       // Assert.assertTrue(loginPage.isReturningCustomerHeaderExists());
        Assert.assertTrue(loginPage.isloginBreadCrumbExists());
        loginPage.navigateToForgotPasswordPage();
        loginPage.waitForPageLoad(1000);
        ChainTestListener.log("navigate back to login pge");
        driver.navigate().back();

    }





}
