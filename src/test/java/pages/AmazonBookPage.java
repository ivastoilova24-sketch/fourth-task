package pages;


import org.junit.Assert;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;


public class AmazonBookPage extends BasePage {

    private static final Logger log = LoggerFactory.getLogger(AmazonBookPage.class);

    @FindBy(id = "productTitle")
    private WebElement productTitle;

    @FindBy(xpath = "//span[@class='slot-title']")
    private List<WebElement> bookTypes;

    @FindBy(xpath = "//span[contains(@class,'-badge')]")
    private WebElement bookBadge;

    @FindBy(xpath = "(//span[@class='a-price-whole'])[1]")
    private WebElement bookWholePrice;

    @FindBy(xpath = "(//span[@class='a-price-fraction'])[1]")
    private WebElement bookFractionPrice;

    @FindBy(id = "add-to-cart-button")
    private WebElement addToBasketButton;

    @FindBy(xpath = "//span[@id='sw-gtc']//a[contains(text(),'Go to basket')]")
    private WebElement editBasketButton;

    @FindBy(id = "NATC_SMART_WAGON_CONF_MSG_SUCCESS")
    private WebElement successMessage;

    //title
    //(//span[@class='a-truncate-cut'])[1]
    //paper type
    //span[contains(@class,'product-binding')]
    //singlePrice
    //span[contains(@class,'product-price')]
    //total_price
    //span[@id='sc-subtotal-amount-activecart']//span
    //quantity
    //span[@data-a-selector='value']




    public AmazonBookPage(WebDriver driver) {
        super(driver);
    }


    public boolean isBookPageDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(productTitle)).isDisplayed();
    }



    public String getBookTitle() {
        return wait.until(ExpectedConditions.visibilityOf(productTitle)).getText();
    }

    public void findAndSelectBookType(String bookType) {
        boolean isBookTypeExists = false;
        for (WebElement element : bookTypes) {
            if (element.getText().contains(bookType)) {
                element.click();
                isBookTypeExists = true;
                break;
            }
        }

        if (!isBookTypeExists) {
            Assert.fail("Book Type " + bookType + " is not existing.");
        }


    }



    public void getBadgeIfExists() {
        try {
            bookBadge.isDisplayed();
        } catch (NoSuchElementException e) {

            log.info("Badge is not existing for your book.");
        }
    }


    private String getBookWholePrice() {
       return bookWholePrice.getText();
    }

    private String getBookFractionPrice() {
        return bookFractionPrice.getText();
    }

    public String getProductPrice() {
        return getBookWholePrice() + "." + getBookFractionPrice();
    }

    public void addBookToCart() {
        addToBasketButton.click();
    }

    public void checkBasketSuccess() {
        successMessage.isDisplayed();
        editBasketButton.click();
    }
}