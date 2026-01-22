
package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CabsPage {

    private WebDriver driver;

    // ------ your same XPaths converted to By locators ------
    By closinglogin = By.xpath("//span[@class='commonModal__close']");
    By clickSpan = By.xpath("//li[contains(text(), 'One Way')]");
    By clickCab = By.xpath("//li[@data-cy='menu_Cabs']");
    By clickFromBox = By.xpath("//input[@data-cy='fromCity']");
    By clickDelhi = By.xpath("//li[@id='react-autowhatever-1-section-0-item-0']");
    By clickToBox = By.xpath("//div[@class='csw_inputBox searchToCity  increaseHeight mcRevamp']");
    By clickManali = By.xpath("//span[(text()='Manali, Himachal Pradesh, India')]");
    By clickCalendarInputBox = By.xpath("//div[@data-cy='OutstationOneWayWidget_60']");
    By clickDate = By.xpath("//div[@aria-label='Mon Feb 23 2026']");
    By clickPickUpDate = By.xpath("//div[@data-cy='OutstationOneWayWidget_62']");
    By clickhours = By.xpath("//span[text() = '06  Hr']");
    By clickmin = By.xpath("//span[text() = '30  min']");
    By clickApply = By.xpath("//div[@class='applyBtn']");
    By clickSearch = By.xpath("//a[text() = 'Search']");
    By clickSuv = By.xpath("//span[text() = 'SUV']");

    // constructor
    public CabsPage(WebDriver driver) {
        this.driver = driver;
    }

    // -------- methods using your locators --------

    public void closeLoginPopup() {
        try {
            driver.findElement(closinglogin).click();
        } catch (Exception e) {
            System.out.println("Login popup not shown");
        }
    }

    public void clickCabsMenu() {
        driver.findElement(clickCab).click();
    }

    public void selectOneWay() {
        driver.findElement(clickSpan).click();
    }

    public void enterFromCity() {
        driver.findElement(clickFromBox).click();
        driver.findElement(clickFromBox).sendKeys("Delhi");
        driver.findElement(clickDelhi).click();
    }

    public void enterToCity() {
        driver.findElement(clickToBox).click();
        driver.findElement(clickToBox).sendKeys("Manali");
        driver.findElement(clickManali).click();
    }

    public void selectDate() {
        driver.findElement(clickCalendarInputBox).click();
        driver.findElement(clickDate).click();
        driver.findElement(clickPickUpDate).click();
    }

    public void selectTime() {
        driver.findElement(clickhours).click();
        driver.findElement(clickmin).click();
        driver.findElement(clickApply).click();
    }

    public void selectSUV() {
        driver.findElement(clickSuv).click();
    }

    public void clickSearchButton() {
        driver.findElement(clickSearch).click();
    }
}
