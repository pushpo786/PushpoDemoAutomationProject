package pages;
import core.ElementLocator;
import org.openqa.selenium.WebDriver;

public class BestBuyHomepage {
    private final WebDriver driver;
    private final ElementLocator el;

    public BestBuyHomepage(WebDriver driver) {
        this.driver = driver;
        this.el = new ElementLocator(driver, 10);
    }

    public boolean isLogoDisplayed() {
        return el.isDisplayed(ElementLocator.LOGO);
    }

    public void openHome(String url) {
        driver.get(url);
    }

    public void search(String text) {
        el.type(ElementLocator.SEARCH_BOX, text);
        //el.click(ElementLocator.SEARCH_BUTTON);
    }
    }


