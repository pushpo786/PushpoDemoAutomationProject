package core;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ElementLocator extends BaseTest{
    private final WebDriver driver;
    private final WebDriverWait wait;

    public ElementLocator(WebDriver driver, int timeoutSeconds) {
        if (driver == null) {
            throw new IllegalStateException(
                    "WebDriver is null. Ensure BaseTest.initDriver() is called before creating ElementLocator/page objects.");
        }
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    }
    private ElementLocator(WebDriver driver, WebDriverWait wait){
        this.driver = driver;
        this.wait = wait;
    }

    //  locators
    public static final By LOGO = By.xpath("//div[@class='dnm-LogoLV']");
    public static final By SEARCH_BOX = By.id("autocomplete-search-bar");
    public static final By SEARCH_BUTTON = By.xpath("//*[@id='autocomplete-search-button']");
    public static final By bestBuy_US = By.xpath("//a[@class='us-link']//img");
    public static final By searchResultText = By.xpath("//div[@class='results-title']");
}



