package stepDefinitions;
import core.BaseTest;
import core.ElementLocator;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pages.BestBuyHomepage;
import utils.Utils;

import java.time.Duration;

public class BestBuyHomepageSteps extends BaseTest{

    private BestBuyHomepage bestBuy;

    @Given("User on Best Buy homepage")
    public void user_on_best_buy_homepage() {
        if (BaseTest.driver == null) {
            BaseTest.initDriver();
        }
        if (BaseTest.env == null) {
            // attempt to load properties if not present
            BaseTest.initDriver();
        }
        String url = BaseTest.env != null ? BaseTest.env.getProperty("base.url") : "https://www.bestbuy.com";
        // lazy init page object after driver is ready
        bestBuy = new BestBuyHomepage(BaseTest.driver);
        bestBuy.openHome(url);
        if (bestBuy == null) {
            bestBuy = new BestBuyHomepage(BaseTest.driver);
        }
        Assert.assertTrue(bestBuy.isLogoDisplayed(), "BestBuy logo is not visible");
        //click(ElementLocator.bestBuy_US);
    }

    @Then("user should see BestBuy logo")
    public void user_should_see_bestbuy_logo() {
        // ensure page object exists (in case step ordering differs)
        if (bestBuy == null) {
            bestBuy = new BestBuyHomepage(BaseTest.driver);
        }
        //Utils.takeScreenshot(driver, "BestBuy_Homepage");
        Assert.assertTrue(bestBuy.isLogoDisplayed(), "BestBuy logo is not visible");
    }

    @When("user clicks on search box")
    public void user_clicks_on_search_box() {
        click(ElementLocator.SEARCH_BOX);
    }

    @When("enters product name as {string}")
    public void enters_product_name_as(String productName) {
        bestBuy.search(productName);
    }

    @When("clicks on search button")
    public void clicks_on_search_button() {
    click(ElementLocator.SEARCH_BUTTON);
    //Utils.takeScreenshot(driver, "Results for 'laptop' in Laptops (9250)");
    }

    @Then("user should see results for product name as {string}")
    public void user_should_see_results_for_product_name_as(String string) {
        WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(15));
        explicitWait.until(d -> d.findElement(ElementLocator.searchResultText).isDisplayed());
        click(ElementLocator.searchResultText);
        Utils.takeScreenshot(driver, "Results for 'laptop'", driver.findElement(ElementLocator.searchResultText), "yellow", "red");
    }

    @When("user clicks on Account icon")
    public void user_clicks_on_account_icon() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
    @When("clicks on Create Account button")
    public void clicks_on_create_account_button() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
    @Then("user should see Create Account page")
    public void user_should_see_create_account_page() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

}
