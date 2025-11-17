package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObject.HomePage;
import PageObject.ProductsPage;
import TestBase.CommonClass;

public class TC01_VerifySearchResultsAppear extends CommonClass {

    @Test(priority = 0, description = "Verify that valid product search displays correct results")
    public void verifyResultsAppear() {  

        logger.info("===== Starting Test: TC01_ValidSearchResultsAppear =====");

        logger.info("Opening Home Page...");
        HomePage homePage = new HomePage(driver);
        homePage.clickHome();
        homePage.clickProducts();

        logger.info("Searching for product...");
        ProductsPage productsPage = new ProductsPage(driver);
        String expectedProduct = P.getProperty("ProductName");
        productsPage.enterProductInSearchBox(expectedProduct);
        productsPage.clickSearchButton();
 
        logger.info("Validating search results...");
        Assert.assertTrue(productsPage.isSearchedProductDisplayed(),
                "No searched products present!" );
        
        logger.info("===== Finished Test: TC01_ValidSearchResultsAppear =====");
    }
}

