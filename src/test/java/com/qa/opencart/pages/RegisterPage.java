package com.qa.opencart.pages;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.opencart.utilities.WebDriverUtils;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage extends WebDriverUtils {
        public RegisterPage(WebDriver driver) {
            super(driver);
            PageFactory.initElements(driver, this);
        }

        @FindBy(css = "div[id='content'] h1")
        private WebElement registerAccountHeader;
        @FindBy(css = "div[id='content'] p a")
        private WebElement registerAccountLoginLink;
        @FindBy(css = "fieldset[id='account'] legend")
        private WebElement personalDetailsLegendLink;
        @FindBy(id = "input-firstname")
        private WebElement firstNameEditBox;
        @FindBy(name = "lastname")
        private WebElement lastNameEditBox;
        @FindBy(css = "#input-email")
        private WebElement emailEditBox;
        @FindBy(css = "#input-telephone")
        private WebElement telephoneEditBOx;
        @FindBy(id = "input-password")
        private WebElement passwordEditBox;
        @FindBy(id = "input-confirm")
        private WebElement confirmPasswordEditBox;
        @FindBy(xpath = "//input[@name='newsletter' and @value='1']")
        private WebElement subscribeYesRadioButton;
        @FindBy(xpath = "//i[@class='fa fa-home']")
        private WebElement homeIcon;
        @FindBy(xpath = "input[@name='newsletter' and @value='0']")
        private WebElement subscribeNoRadioButton;
        @FindBy(xpath = "//input[@name='agree']")
        private WebElement privacypolicyCheckBox;
        @FindBy(xpath = "//input[@value='Continue']")
        private WebElement continueButton;
        @FindBy(xpath = "//div[@class='alert alert-danger alert-dismissible']")
        private WebElement agreeErrorMessage;
        @FindBy(xpath = "//ul[@class='breadcrumb']//a[normalize-space()='Register']")
        private WebElement registerBreadcrumb;
        @FindBy(css = "div[id='content'] h1")
        private WebElement accountCreatedHeader;
        @FindBy(xpath = "//p[contains(text(),Congratulations! Your new account has been successfully created")
        private WebElement accountCreatedSuccessMsg;
        @FindBy(xpath = "//*[@id='common-success']/ul/li[3]/a")
        private WebElement accountCreatedBreadcrumbSuccessLink;
        @FindBy(xpath = "//*[@id='content']/div/div/a")
        private WebElement accountCreatedContinueBtn;

        public String getRegisterPageTitle() {
            return getTitle();
        }

        public String getFirstNameEditBox() throws InterruptedException {
            return getElementAttributeValue(firstNameEditBox, "value");
        }

        public void setFirstNameEditBox(String firstName) throws InterruptedException {
            type(firstNameEditBox, firstName);
        }

        public String getLastNameEditBox() throws InterruptedException {
            return getElementAttributeValue(lastNameEditBox, "value");
        }

        public void setLastNameEditBox(String lastName) throws InterruptedException {
            type(lastNameEditBox, lastName);
        }

        public String getEmailEditbox() throws InterruptedException {
            return getElementAttributeValue(emailEditBox, "value");
        }

        public void setEmailEditBox(String email) throws InterruptedException {
            type(emailEditBox, email);
        }

        public String getTelephoneEditbox() throws InterruptedException {
            return getElementAttributeValue(telephoneEditBOx, "value");
        }

        public void setTelephoneEditBox(String telephone) throws InterruptedException {
            type(telephoneEditBOx, telephone);
        }

        public String getPasswordEditbox() throws InterruptedException {
            return getElementAttributeValue(passwordEditBox, "value");
        }

        public void setPasswordEditBox(String password) throws InterruptedException {
            type(passwordEditBox, password);
        }

        public String getConfirmPasswordEditbox() throws InterruptedException {
            return getElementAttributeValue(confirmPasswordEditBox, "value");
        }

        public void setConfirmPasswordEditBox(String confirmPassword) throws InterruptedException {
            type(confirmPasswordEditBox, confirmPassword);
        }

        public void navigateToLoginPage() {
            try {
                ChainTestListener.log("click on login link");
                click(registerAccountLoginLink);
            } catch (NoSuchElementException | InterruptedException ex) {
                ChainTestListener.log("unable to click");
            }
        }

        public boolean isRegisterAccountHeaderExists() {
            return registerAccountHeader.isDisplayed();
        }

        public boolean isPersonalDetailLegendTextExists() {
            return personalDetailsLegendLink.isDisplayed();
        }

        public boolean isRegisterBreadcrumbExists() {
            return registerBreadcrumb.isDisplayed();
        }

        public boolean isAccountCreatedHeaderExists() {
            return accountCreatedHeader.isDisplayed();
        }

        public boolean isAccountcreatedBreadcrumbSuccessLinkExists() {
            return accountCreatedBreadcrumbSuccessLink.isDisplayed();
        }

        public WebElement getAccountcreatedBreadcrumbSuccessLinkExists() {
            return accountCreatedBreadcrumbSuccessLink;
        }

        public WebElement getAccountCreatedHeaderExists() {
            return accountCreatedHeader;
        }

        public void clickOnContinueButton() {
            ChainTestListener.log("click on continue button");
            try {
                if (continueButton.isDisplayed() && continueButton.isEnabled()) {
                    click(continueButton);
                }
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        }

        public void clickOnAccountCreatedContinueButton() {
            ChainTestListener.log("click on account created continue link");
            try {
                if (accountCreatedContinueBtn.isDisplayed() && accountCreatedContinueBtn.isEnabled()) {
                    click(accountCreatedContinueBtn);
                }
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        }

        public void selectSubscribe(String option) {
            try {
                ChainTestListener.log("select newsletter subscription option");
                if (option.equalsIgnoreCase("yes")) {
                    ChainTestListener.log("select yes radio button");
                    click(subscribeYesRadioButton);
                } else {
                    ChainTestListener.log("Select no radio button");
                    click(subscribeNoRadioButton);
                }
            } catch (java.util.NoSuchElementException | InterruptedException ex) {
                ChainTestListener.log("element not found" + ex.getMessage());
            }
        }
        public void checkAgreeCheckBox(){
            try{
                ChainTestListener.log("select agree checkbox option");
                if(!privacypolicyCheckBox.isSelected()){
                    click(privacypolicyCheckBox);
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        public void navigateToHomePage() throws InterruptedException {
            click(homeIcon);
        }
        public String getAgreeWarningErrorMsg(){
            return agreeErrorMessage.getText();
        }
        public String getAccountCreatedSucMsg(){
            return accountCreatedSuccessMsg.getText();
        }
        public void setPersonalDetails(String fname,String lname,String email,String tel) throws InterruptedException {
            setFirstNameEditBox(fname);
            setLastNameEditBox(lname);
            setEmailEditBox(email);
            setTelephoneEditBox(tel);
        }
        public void setPassword(String pwd,String confirmPwd) throws InterruptedException {
            setPasswordEditBox(pwd);
            setConfirmPasswordEditBox(confirmPwd);
        }
    }

