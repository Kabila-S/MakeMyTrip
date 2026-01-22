package org.example.driver;

import org.example.utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver newDriver(String browser, boolean headless) {
        return switch (browser.toLowerCase()) {
            case "chrome" -> createChrome(headless);
            case "firefox" -> createFirefox(headless);
            case "edge" -> createEdge(headless);
            default -> throw new IllegalArgumentException("Unsupported: " + browser);
        };
    }

    private static WebDriver createChrome(boolean headless) {
        // WebDriverManager.chromedriver().setup(); // optional if not relying on Selenium Manager
        ChromeOptions options = new ChromeOptions();
        if (headless) {
            options.addArguments("--headless=new", "--window-size=1920,1080");
        }

        return new ChromeDriver(options);
    }

    private static WebDriver createFirefox(boolean headless) {
        // WebDriverManager.firefoxdriver().setup(); // optional
        FirefoxOptions options = new FirefoxOptions();

        if (headless) {
            options.addArguments("--headless"); // GeckoDriver uses this flag
        }


        FirefoxDriver driver = new FirefoxDriver(options);

        if (headless) {
            driver.manage().window().setSize(new org.openqa.selenium.Dimension(1920, 1080));
        }
        return driver;
    }


    private static WebDriver createEdge(boolean headless) {
        EdgeOptions options = new EdgeOptions();

        if (headless) {
            options.addArguments("--headless=new", "--window-size=1920,1080");
        }

        return new EdgeDriver(options);
    }
}