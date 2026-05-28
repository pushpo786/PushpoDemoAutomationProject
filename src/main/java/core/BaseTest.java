package core;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.Utils;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.By;

public class BaseTest {

    public static WebDriver driver;
    public static Properties env;
    public static WebDriverWait wait;


    public static synchronized void initDriver() {
        if (driver != null) {
            return;
        }

        env = Utils.loadProperties("/config/env.properties");
        if (env == null) {
            env = new Properties();
        }

        String browser = env.getProperty("browser", "chrome").trim().toLowerCase();
        int implicit;
        try {
            implicit = Integer.parseInt(env.getProperty("implicit.wait", "10").trim());
        } catch (NumberFormatException e) {
            implicit = 10;
        }

        try {
            switch (browser) {
                case "chrome-headless":
                    WebDriverManager.chromedriver().setup();
                    ChromeOptions headlessChromeOptions = new ChromeOptions();
                    headlessChromeOptions.addArguments("--headless=new", "--disable-gpu", "--window-size=1920,1080");
                    driver = new ChromeDriver(headlessChromeOptions);
                    break;

                case "chrome":
                    WebDriverManager.chromedriver().setup();
                    ChromeOptions chromeOptions = new ChromeOptions();
                    chromeOptions.addArguments("--disable-gpu");
                    driver = new ChromeDriver(chromeOptions);
                    break;

                case "firefox-headless":
                    WebDriverManager.firefoxdriver().setup();
                    FirefoxOptions headlessFirefox = new FirefoxOptions();
                    headlessFirefox.setHeadless(true);
                    driver = new FirefoxDriver(headlessFirefox);
                    break;

                case "firefox":
                    WebDriverManager.firefoxdriver().setup();
                    FirefoxOptions firefoxOptions = new FirefoxOptions();
                    driver = new FirefoxDriver(firefoxOptions);
                    break;

                case "edge-headless":
                    WebDriverManager.edgedriver().setup();
                    EdgeOptions headlessEdge = new EdgeOptions();
                    headlessEdge.addArguments("--headless=new", "--window-size=1920,1080");
                    driver = new EdgeDriver(headlessEdge);
                    break;

                case "edge":
                    WebDriverManager.edgedriver().setup();
                    EdgeOptions edgeOptions = new EdgeOptions();
                    driver = new EdgeDriver(edgeOptions);
                    break;

                case "safari":
                    // SafariDriver is provided by Safari on macOS (ensure 'Allow Remote Automation' is enabled)
                    driver = new SafariDriver();
                    break;

                default:
                    WebDriverManager.chromedriver().setup();
                    driver = new ChromeDriver();
                    break;
            }

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicit));
            wait = new WebDriverWait(driver, Duration.ofSeconds(Math.max(implicit, 10)));
            try {
                driver.manage().window().maximize();
            } catch (Exception ignored) {
            }
        } catch (Exception e) {
            // if driver creation fails, ensure driver is null and rethrow as runtime for visibility
            driver = null;
            wait = null;
            throw new RuntimeException("Failed to initialize WebDriver for browser: " + browser, e);
        }
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
            wait = null;
            env = null;
        }
    }

    public static void click(WebElement element){
        try{
            if(element != null && element.isDisplayed()){
                element.click();
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public WebElement find(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public void click(By locator) {
        WebElement el = find(locator);
        el.click();
    }

    public void type(By locator, String text) {
        WebElement el = find(locator);
        el.clear();
        el.sendKeys(text);
    }

    public String getText(By locator) {
        return find(locator).getText();
    }

    public boolean isDisplayed(By locator) {
        try {
            return find(locator).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

}
