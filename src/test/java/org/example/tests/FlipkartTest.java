package org.example.tests;

import org.example.base.BaseTest;
import org.example.pages.FlipkartPage;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class FlipkartTest extends BaseTest {
    FlipkartPage flipkart;
    List<WebElement> names;
    List<WebElement> prices;


    @Test(priority = 1)
    public void testSearchMobile() throws InterruptedException {
        flipkart = new FlipkartPage(driver, wait);
        flipkart.searchFor("mobiles ", "mobiles under 15000");
    }

    @Test(priority = 2)
    public void testFilterApply() throws InterruptedException {
        flipkart.filterMaxPrice("10000");
        flipkart.clickNewestFirst();
        Thread.sleep(5000);
        names = flipkart.getResultsNames();
        prices = flipkart.getResultsPrices();
    }

    @Test(priority = 3)
    public void testGetResult() throws InterruptedException{
        System.out.println("Printing First 5 Results:");
        for (int i = 0; i < 5 && i < names.size(); i++) {
            System.out.println((i + 1) + ". " + names.get(i).getText() + " | " + prices.get(i).getText());
        }

        String firstPriceRow = flipkart.getResultsPrices().get(0).getText();
        String firstNameRow = flipkart.getResultsNames().get(0).getText();
        int price = Integer.parseInt(firstPriceRow.replaceAll("[^0-9]", ""));

        System.out.println("First Mobile: ");
        System.out.println(firstNameRow +" -> " +price);
        Assert.assertNotNull(firstPriceRow);
        Assert.assertNotNull(firstNameRow);
        Assert.assertTrue(price < 30000, "Price validation failed!");
        System.out.println("Price validation Passed!!!");
    }
}