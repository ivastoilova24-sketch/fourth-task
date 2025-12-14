package pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;


public class AmazonBasketPage extends BasePage {

    private static final Logger log = LoggerFactory.getLogger(AmazonBasketPage.class);

    @FindBy(xpath = "(//span[@class='a-truncate-cut'])[1]")
    private WebElement productTitle;

    @FindBy(xpath = "//span[contains(@class,'product-binding')]")
    private WebElement productType;

    @FindBy(xpath = "//span[@data-a-selector='value']")
    private WebElement productQuantity;

    @FindBy(xpath = "//span[contains(@class,'product-price')]")
    private WebElement productPrice;

    @FindBy(xpath = "//span[@id='sc-subtotal-amount-activecart']//span")
    private WebElement basketTotalPrice;


    public AmazonBasketPage(WebDriver driver) {
        super(driver);
    }


    public String getTitleText() {
        return productTitle.getText();
    }

    public String getProductType() {
        return productType.getText();
    }

    public String getProductQuantity() {
        return productQuantity.getText();
    }

    public String getProductPrice() {
        return productPrice.getText();

    }

    public String getBasketTotalPrice() {
        return basketTotalPrice.getText();

    }



}