package PageObject;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductsPage extends BasePage {
	public ProductsPage(WebDriver driver) { 
		super(driver);
		// TODO Auto-generated constructor stub
	}

	private String ProductName;
	
	//  ************** Locators**************
	
	@FindBy(xpath = "//input[contains(@placeholder,'Search Product')]")
	private WebElement searchProductField;

	@FindBy(xpath = "//button[contains(@id,'submit_search')]")
	private WebElement submitSearchButton;

	@FindBy(xpath = "//div[contains(@class,'productinfo text-center')]//child::p")
	private List<WebElement> ProductNameList; 
	
	@FindBy(xpath = "//div[contains(@class,'productinfo text-center')]//child::h2")
	private List<WebElement> ProductPriceList; 
	
	@FindBy(xpath = "(//i[@class='fa fa-shopping-cart'])[2]")
	private WebElement addToCartLink; 
	
	@FindBy(xpath = "//u[normalize-space(text())='View Cart']")
	private WebElement viewCartLink; 
	
	// ************** Actions**************
	    public void clickSearchButton() {
	    submitSearchButton.click();
	}
	
	    public void enterProductInSearchBox(String productName) {
	    searchProductField.clear(); 
	    searchProductField.sendKeys(productName);
	    ProductName=productName; 
	} 

   //Verify searched product appears in the product results list.
	public boolean isSearchedProductDisplayed() { 
        waitForVisibility(ProductNameList.get(0));  
        for (WebElement product : ProductNameList) {
            String text = product.getText().toLowerCase();
            if (text.contains(ProductName.toLowerCase())) {
                return true;
            }
        } 
        return false;
    }	
	
	   // Returns  productName before adding it to the cart.
	    public String getProductNameBeforeAddToCart(int productNameNumber ) {
	    waitForVisibility(ProductNameList.get(productNameNumber)); 
	    String text =ProductNameList.get(productNameNumber).getText().trim();
	    return text;
	}

	     // Returns  productPrice before adding it to the cart.
	       public String getProductPriceBeforeAddToCart(int productPriceNumber) {
		   waitForVisibility(ProductPriceList.get( productPriceNumber));
		   String text= ProductPriceList.get( productPriceNumber).getText().trim();
		   return text;
	} 

    //to click on add to cart button
    public void clickAddToCart() {
    	waitForClickable(addToCartLink);
           addToCartLink.click();
}
    // to click View Cart
	   public void clickViewCart() {
		waitForClickable(viewCartLink);
	        viewCartLink.click();
	    }
}
