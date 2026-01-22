package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

     WebDriver driver;

        By cabsMenu = By.xpath("//span[text()='Cabs']");

        public HomePage(WebDriver driver) { this.driver = driver; }

        public void openCabs() {
            driver.findElement(cabsMenu).click();
        }
    }


