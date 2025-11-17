package TestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import PageObject.CartPage;
import PageObject.HomePage;
import PageObject.ProductsPage;
import TestBase.CommonClass;

public class TC02_VerifyCartReflectsCorrectItemAndTotal extends CommonClass  {

    @Test(priority = 0, description = "Verify that Cart Reflects Correct Item And Total")
    public void VerifyCartReflectsCorrectItemAndTotal() { 

        logger.info("===== Starting Test: C02_VerifyCartReflectsCorrectItemAndTotal=====");

        SoftAssert sa = new SoftAssert();

        logger.info("Opening Home Page...");
        HomePage homePage = new HomePage(driver);
        homePage.clickHome();
        homePage.clickProducts();
        
        logger.info("Opening Product Page...");
        String productNumber = P.getProperty("ProductIndex").trim(); 
        int productValue = Integer.parseInt(productNumber);             
      
        ProductsPage productsPage = new ProductsPage(driver);
        String productNameBeforeAddingCart = productsPage.getProductNameBeforeAddToCart(productValue);
        String productpriceBeforeAddingCart = productsPage.getProductPriceBeforeAddToCart(productValue);

        JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("window.scrollBy(0, 500);");
        logger.info("dynamic xpath execute...");
        driver.findElement(By.xpath("//a[@href='/product_details/"+(productValue+1)+"']")).click();
     
        productsPage.clickAddToCart();
        productsPage.clickViewCart();
        
        logger.info("Opening Cart Page..."); 
        CartPage cartPage = new CartPage(driver); 
        String ProductNameAfterAddToCart = cartPage.getProductNameAfterAddToCart();
        String ProductPriceAfterAddToCart = cartPage.getProductPriceAfterAddToCart();
       
        logger.info("Validate product name and price...");
        sa.assertEquals(productNameBeforeAddingCart, ProductNameAfterAddToCart, "name mismatch");
        sa.assertEquals(productpriceBeforeAddingCart, ProductPriceAfterAddToCart, "price mismatch");
        sa.assertAll();
        logger.info("===== Finished Test:: C02_VerifyCartReflectsCorrectItemAndTotal=====");
    }
}
