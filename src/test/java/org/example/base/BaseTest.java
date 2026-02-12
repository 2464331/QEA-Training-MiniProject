package org.example.base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;
import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;

    private void handlePopUp() {
        try {
            if (!driver.findElements(By.xpath("//span[@class='_30XB9F']")).isEmpty()) {
                driver.findElement(By.xpath("//span[@class='_30XB9F']")).click();
            }
        } catch (Exception e) {
            System.out.println("No popup appeared.");
        }
    }

    @Parameters("browser")
    @BeforeClass
    public void setUp(@Optional("edge") String browser) {
        if(browser=="chrome") {
            driver = new ChromeDriver();
        } else{
            driver = new EdgeDriver();
        }
        driver.get("https://www.flipkart.com/");
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        handlePopUp();
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}