package org.example.driver;

import org.example.utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverManager {


        private DriverManager() {}

        private static final ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();
        public static void initDriver() {

            ChromeOptions options = new ChromeOptions();

            WebDriver driver = new ChromeDriver(options);
            driver.manage().window().maximize();

            tlDriver.set(driver);
        }

        public static WebDriver getDriver() {
            if (tlDriver.get() == null) {
                throw new IllegalStateException("Driver not initialized! Call initDriver() FIRST.");
            }
            return tlDriver.get();
        }

        public static void quitDriver() {
            if (tlDriver.get() != null) {
                tlDriver.get().quit();
                tlDriver.remove();
            }
        }
    }
