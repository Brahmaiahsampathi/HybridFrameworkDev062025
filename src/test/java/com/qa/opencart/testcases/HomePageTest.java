package com.qa.opencart.testcases;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.opencart.factory.TestBase;
import com.qa.opencart.pages.HomePage;
import com.qa.opencart.pages.LoginPage;
import com.qa.opencart.pages.PageFactoryManager;
import com.qa.opencart.pages.RegisterPage;
import com.qa.opencart.utilities.Constants;
import org.apache.commons.math3.analysis.function.Constant;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class HomePageTest extends TestBase {
    private HomePage homePage;
    private LoginPage loginPage;
    private RegisterPage registerPage;

    @BeforeClass
    public void pageClassesSetup(){
        PageFactoryManager pageFactoryManager = new PageFactoryManager(driver);
        homePage = pageFactoryManager.getHomePage();
        loginPage = pageFactoryManager.getLoginPage();
        registerPage = pageFactoryManager.getRegisterPage();
    }

    @Test(description = "TC01 Verify the opencart Home page title")
    public void TC01_Verify_the_opencart_Home_page_title_(){
        ChainTestListener.log("TC01_Verify_the_opencart_Home_page_title_");
        Assert.assertEquals(homePage.getTitle(), Constants.HOME_PAGE_TITLE);

    }

    @Test(description ="TC02-verify the logo")
    public void TC02_verify_the_logo_test(){
        ChainTestListener.log("TC02-verify the logo");
        Assert.assertTrue(homePage.isOpenCartLogoExists(),"opencart logo does not exists");
    }
    @Test(description ="TC03_verify the feature product cart size")
    public void TC03_verify_the_feature_product_cart_size_test(){
        ChainTestListener.log("TC03_verify_the_feature_product_cart_size");
        Assert.assertTrue(homePage.getFeaturedProductsCount()==4,"featured products count is mismatched");
    }
    @Test(description ="TC04_navigate to register page from home page")
    public void TC04_navigate_to_register_page_test() throws InterruptedException {
        ChainTestListener.log("TC04_navigate_to_register_page_test");
        homePage.navigateToRegister();
        registerPage.waitForPageLoad(1000);
        ChainTestListener.log("verify register page title");
        Assert.assertEquals(registerPage.getRegisterPageTitle(),Constants.REGISTRATION_PAGE_TITLE);
        ChainTestListener.log("navigate back to home page");
        registerPage.navigateToHomePage();
    }
    @Test(description ="TC05_navigate to login page from home page")
    public void TC05_navigate_to_login_page_test() throws InterruptedException {
        ChainTestListener.log("TC04_navigate_to_login_page_test");
        homePage.navigateToLogin();
        loginPage.waitForPageLoad(1000);
        ChainTestListener.log("verify login page title");
        Assert.assertEquals(loginPage.getLoginPageTitle(), Constants.LOGIN_PAGE_TITLE);
        ChainTestListener.log("navigate back to home page");
        loginPage.navigateToHomePage();
    }

}
