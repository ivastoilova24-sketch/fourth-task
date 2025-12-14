package steps;


import hooks.Hooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pages.AmazonBookPage;


public class AmazonBookSteps {


    WebDriver driver;
    AmazonBookPage bookPage;
    public static String bookPrice = "";

    @Then("I should see the book details are correct")
    public void i_should_see_the_book_details() {
        setUpDriverOnBookPage();
        Assert.assertTrue(bookPage.isBookPageDisplayed());
        Assert.assertTrue(bookPage.getBookTitle().contains(AmazonHomeSteps.bookUnderTest));
    }

    @When("I select type as {string}")
    public void i_select_book_type(String bookType) {
        bookPage.findAndSelectBookType(bookType);
    }

    @And("I verify book details")
    public void i_verify_book_details() {
        bookPage.getBadgeIfExists();
        bookPrice = bookPage.getProductPrice();
        Assert.assertFalse(bookPrice.isEmpty());

    }

    @And("I add book to the basket")
    public void i_add_book_in_cart() {
        bookPage.addBookToCart();


    }

    @Then("I verify product is added correctly in basket")
    public void i_verify_book_in_basket() {
        bookPage.checkBasketSuccess();
    }

    private void setUpDriverOnBookPage() {
        driver = Hooks.getDriver();
        bookPage =  new AmazonBookPage(driver);

    }
}