
package org.example.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.List;

public class FlipkartPage {
    WebDriver driver;
    WebDriverWait wait;

    By searchBox = By.name("q");
    By priceDropdown = By.xpath("//div[@class='WoGl7t']//select");
    By productNames = By.className("RG5Slk");
    By productPrices = By.xpath("//div[@class='hZ3P6w DeU9vF']");
    By newestSort = By.xpath("//div[text()='Newest First']");

    public FlipkartPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void searchFor(String text, String suggestion) {
        WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        search.sendKeys(text);
        By suggPath = By.xpath("//li//div[contains(translate(., 'M', 'm'), '" + suggestion + "')]");
        wait.until(ExpectedConditions.elementToBeClickable(suggPath)).click();
    }

    public void filterMaxPrice(String value) throws InterruptedException {
        WebElement dropdown = wait.until(ExpectedConditions.presenceOfElementLocated(priceDropdown));
        new Select(dropdown).selectByValue(value);
    }


    public void clickNewestFirst() {
        wait.until(ExpectedConditions.elementToBeClickable(newestSort)).click();
    }


    public List<WebElement> getResultsNames() {
        return driver.findElements(productNames);
    }


    public List<WebElement> getResultsPrices() {
        return driver.findElements(productPrices);
    }
}