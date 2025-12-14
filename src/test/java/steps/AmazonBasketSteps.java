package steps;


import hooks.Hooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pages.AmazonBasketPage;
import pages.AmazonBookPage;
import pages.AmazonHomePage;


public class AmazonBasketSteps {


    WebDriver driver;
    AmazonBasketPage basketPage;

    @Then("I should see the {string} book details correct in basket")
    public void i_should_see_the_book_details_page(String type) {
        setUpDriverOnBasketPage();
        Assert.assertEquals("1", basketPage.getProductQuantity());
        Assert.assertTrue(basketPage.getProductPrice().contains(AmazonBookSteps.bookPrice));
        Assert.assertTrue(basketPage.getTitleText().contains(AmazonHomeSteps.bookUnderTest));
        Assert.assertTrue(basketPage.getBasketTotalPrice().contains(AmazonBookSteps.bookPrice));
        Assert.assertTrue(basketPage.getProductType().contains(type));
    }


    private void setUpDriverOnBasketPage() {
        driver = Hooks.getDriver();
        basketPage =  new AmazonBasketPage(driver);

    }
}