package steps;


import hooks.Hooks;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.AmazonBookPage;
import pages.AmazonHomePage;


public class AmazonHomeSteps {


    WebDriver driver;
    AmazonHomePage homePage;
    public static String bookUnderTest = "";


    @Given("I open the Amazon homepage")
    public void i_open_the_amazon_homepage() {
        driver = Hooks.getDriver();

        homePage = new AmazonHomePage(driver);
        homePage.open();

        Assert.assertTrue(homePage.isPageOpened());
    }


    @When("I search for a book {string}")
    public void i_search_for_a_book(String bookName) {
        bookUnderTest = bookName;
        homePage.searchForBook(bookName);
        Assert.assertTrue(homePage.getFirstBookTitle().contains(bookName));
    }

    @When("I verify first book details")
    public void i_verify_first_book_details() {
        homePage.getBadgeIfExists();
        Assert.assertFalse(homePage.getFirstBookPrice().isEmpty());
    }


    @When("I open the first book result")
    public void i_open_the_first_book_result() {

        homePage.openFirstResult();
    }





}