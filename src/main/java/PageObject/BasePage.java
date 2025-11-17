package PageObject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
	protected WebDriverWait wait;
	public WebDriver driver;
	public BasePage (WebDriver driver){
		this.driver=driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
		PageFactory.initElements(driver, this); 
		}
	   protected void waitForVisibility(WebElement element) {
	        wait.until(ExpectedConditions.visibilityOf(element));
	    }

	    protected void waitForClickable(WebElement element) {
	        wait.until(ExpectedConditions.elementToBeClickable(element));
	    }
	} 
