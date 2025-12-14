package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AmazonHomePage extends BasePage {

    private static final Logger log = LoggerFactory.getLogger(AmazonHomePage.class);
    private final By searchBox = By.id("twotabsearchtextbox");
    private final By searchButton = By.id("nav-search-submit-text");
    private final By acceptCookies = By.id("sp-cc-accept");
    private final By booksCategory = By.xpath("//*[@alt='Books']");
    private final By firstResult =
            By.xpath("(//img[@class='s-image'])[1]");

    private final By locationPopupDismiss = By.xpath("//*[contains(text(), 'Dismiss')]");

    @FindBy(xpath = "(//div[@class='puisg-row'])[1]//div[@id='amazonBadges-capsule-view']")
    private WebElement firstBadgeIcon;

    @FindBy(xpath = "(//div[@data-cy='title-recipe'])[1]//span")
    private WebElement firstResultTitle;

    @FindBy(xpath = "(//div[@data-cy='price-recipe'])[1]//span[@class='a-price-whole']")
    private WebElement firstBookPrice;


    //private final By firstBadgeIcon = By.id("(//div[@class='puisg-row'])[1]//div[@id='amazonBadges-capsule-view']");

    public String bookNameUnderTest = "";

    public AmazonHomePage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://www.amazon.co.uk");
        acceptCookiesIfPresent();
        dismissLocationPopupIfPresent();

        waitFor(searchBox); // HARD guarantee element exists
    }

    private void acceptCookiesIfPresent() {
        try {
            click(acceptCookies);
        } catch (Exception ignored) {
        }
    }

    public boolean isPageOpened() {
        return driver.getTitle().contains("Amazon");
    }

    public void searchForBook(String bookName) {
        bookNameUnderTest = bookName;
        type(searchBox, bookName);
        click(searchButton);
    }

    public String getFirstBookTitle() {


      return firstResultTitle.getText();

    }

    public void openFirstResult() {
        click(firstResult);
    }

    private void dismissLocationPopupIfPresent() {
        try {
            click(locationPopupDismiss);
        } catch (Exception ignored) {
            System.out.println(("Location Pop-up not displayed"));
        }
    }

    public String getFirstBookPrice() {

        return firstBookPrice.getText();
    }

    public void getBadgeIfExists() {
        try {
            firstBadgeIcon.isDisplayed();
        } catch (NoSuchElementException e) {
            log.info("Badge is not existing for your book.");
        }
    }

}