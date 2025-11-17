package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage { 

	public  HomePage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver); 
	}
	//  ************** Locators**************
	
	@FindBy(xpath = "//a[normalize-space(text())='Home']")
	private WebElement homeLink;

	@FindBy(xpath = "//a[normalize-space(text())='Products']")
	private WebElement productsLink;

	// ************** Actions**************

    public void clickHome() {
    	waitForClickable(homeLink);
        homeLink.click();
    }

    public void clickProducts() {
    	waitForClickable(productsLink);
        productsLink.click();
    }

  		
}


