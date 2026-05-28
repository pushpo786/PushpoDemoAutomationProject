package utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class Utils {
    private static final Logger logger = LogManager.getLogger(Utils.class);

    public static Properties loadProperties(String resourcePath) {
        Properties props = new Properties();
        try (InputStream is = Utils.class.getResourceAsStream(resourcePath)) {
            props.load(is);
        } catch (Exception e) {
            logger.error("Unable to load properties: " + resourcePath, e);
        }
        return props;
    }

    // Backwards-compatible method: no highlight
    public static String takeScreenshot(WebDriver driver, String name) {
        return takeScreenshot(driver, name, null, null, null);
    }

    // New overload: highlight `element` with `bgColor` and `borderColor` before taking screenshot
    public static String takeScreenshot(WebDriver driver, String name, WebElement element, String bgColor, String borderColor) {
        String originalStyle = null;
        try {
            // Apply highlight if element provided
            if (element != null && driver instanceof JavascriptExecutor) {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                if (bgColor == null) bgColor = "yellow";
                if (borderColor == null) borderColor = "red";
                // Save original inline style and apply new styles
                originalStyle = (String) js.executeScript(
                        "var e = arguments[0]; var s = e.getAttribute('style') || ''; e.style.backgroundColor = arguments[1]; e.style.border = '3px solid ' + arguments[2]; return s;",
                        element, bgColor, borderColor);
                // brief pause to let browser repaint
                try {
                    Thread.sleep(200);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }

            Path screenshots = Path.of("target", "screenshots");
            Files.createDirectories(screenshots);
            File dest = screenshots.resolve(name + ".png").toFile();

            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);
            Files.copy(src.toPath(), dest.toPath());

            return dest.getAbsolutePath();
        } catch (IOException e) {
            logger.error("Screenshot failed", e);
            return null;
        } finally {
            // Restore original style if we modified it
            if (element != null && originalStyle != null && driver instanceof JavascriptExecutor) {
                try {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].setAttribute('style', arguments[1] || '');", element, originalStyle);
                } catch (Exception restoreEx) {
                    logger.warn("Failed to restore element style after screenshot", restoreEx);
                }
            }
        }
    }
}

