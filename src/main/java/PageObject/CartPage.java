package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//a[contains(@href,'product_details')]")
    private WebElement productName;

    @FindBy(xpath = "//td[@class='cart_price']//p")
    private WebElement productPrice;

    // To fetch Product Name text after add to cart
    public String getProductNameAfterAddToCart() {
        waitForVisibility(productName);
        return productName.getText().trim();
    }

    // To fetch Product Price text after add to cart
    public String getProductPriceAfterAddToCart() {
        waitForVisibility(productPrice);
        return productPrice.getText().trim();
    }
}

