package com.qa.opencart.pages;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.opencart.utilities.WebDriverUtils;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductDetailsPage extends WebDriverUtils {
    public ProductDetailsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "div[id='content'] h1")
    private WebElement productNameHeader;
    @FindBy(xpath = "//ul[@class='thumbnails']//li")
    private List<WebElement> productImageList;
    @FindBy(xpath = "(//div[@id='content']/div/div[2]/ul[@class='list-unstyled'])[position()=1]/li")
    private List<WebElement> productMetaDataList;
    @FindBy(xpath = "(//div[@id='content']/div/div[2]/ul[@class='list-unstyled'])[position()=2]/li")
    private List<WebElement> productPriceList;
    @FindBy(xpath = "//i[@class='fa fa-home']")
    private WebElement homeIcon;
    @FindBy(xpath = "//ul[@class='breadcrumb']//li[1]")
    private WebElement productNameBreadCrumb;
    @FindBy(id = "input-quantity")
    private WebElement quantityEditBox;
    @FindBy(id = "button-cart")
    private WebElement addToCartBtn;
    @FindBy(css = ".alert.alert-success.alert-dismissible")
    private WebElement productAddedToCartSuccessMessage;
    @FindBy(xpath = "//a[normalize-space()='shopping cart']")
    private WebElement shoppingCartLink;

    public String getProductDetailsPageTitle() {
        return getTitle();
    }
    public String getProductName(){
        return  productNameHeader.getText();
    }
    public void navigateToShoppingCartPage(){
        try{
            click(shoppingCartLink);
        } catch (NoSuchElementException | InterruptedException ex) {
            ex.printStackTrace();
        }
    }
    public String getAddToCartSuccessMessage(){
        return productAddedToCartSuccessMessage.getText();
    }
    public int getProductImageCount(){
        return productImageList.size();
    }
    public void clickAddToCartButton(){
        try{
            click(addToCartBtn);
        } catch (NoSuchElementException|InterruptedException ex) {
            ex.printStackTrace();
        }
    }
    public void setQuantity(String quantity) throws InterruptedException {
        type(quantityEditBox,quantity);
    }
    public void navigateToHomePage(){
        try{
            click(homeIcon);
        } catch (NoSuchElementException|InterruptedException ex) {
            ChainTestListener.log("unable to  click icon");
        }
    }
    private Map<String,String> productMap;
    public void getProductMetaData(){
        productMetaDataList.size();
        for(WebElement pmd:productMetaDataList){
            String metaTxt=pmd.getText();
            String[] metaDataArray=metaTxt.split(":");
            ChainTestListener.log("fetch meta key and value");
            String metaKey=metaDataArray[0].trim();
            String metaVal=metaDataArray[1].trim();
            //insert key value to msp
            productMap.put(metaKey,metaVal);
        }
    }
    private void getProductPriceData(){
        productPriceList.size();
        String price=productPriceList.get(0).getText().trim();
        String extraTaxPrice=productPriceList.get(1).getText().trim();
        productMap.put("actualPrice",price);
        productMap.put("actualTaxPrice",extraTaxPrice);
    }
    public Map<String,String> getProductInfo(){
        productMap=new HashMap<>();
        getProductMetaData();
        getProductPriceData();
        return productMap;

    }
}


