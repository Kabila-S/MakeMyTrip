package org.example.utils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Waits {

        // We will wait up to 10 seconds (you can change this number)
        private static final int TIMEOUT = 10;

        // This method creates a WebDriverWait object which we’ll reuse below
        private static WebDriverWait getWait(WebDriver driver) {
            return new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT));
        }

        // 1) Wait until the element is VISIBLE on the page (you can see it)
        public static WebElement visible(WebDriver driver, By locator) {
            return getWait(driver).until(
                    ExpectedConditions.visibilityOfElementLocated(locator)
            );
        }

        // 2) Wait until the element is CLICKABLE (visible + enabled + can be clicked)
        public static WebElement clickable(WebDriver driver, By locator) {
            return getWait(driver).until(
                    ExpectedConditions.elementToBeClickable(locator)
            );
        }

        // 3) Wait until the element is PRESENT in the HTML (may be hidden)
        public static WebElement presence(WebDriver driver, By locator) {
            return getWait(driver).until(
                    ExpectedConditions.presenceOfElementLocated(locator)
            );
        }

        // 4) Wait until the element becomes INVISIBLE (good for loader/spinner)
        public static boolean invisibility(WebDriver driver, By locator) {
            return getWait(driver).until(
                    ExpectedConditions.invisibilityOfElementLocated(locator)
            );
        }
    }


