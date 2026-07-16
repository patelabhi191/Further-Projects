package com.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class GoogleSearchTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");
        driver = new ChromeDriver(options);
    }

    private String getTestPageUrl() {
        return getClass().getClassLoader().getResource("test-page.html").toString();
    }

    @Test
    public void homepageTitleContainsExample() {
        driver.get(getTestPageUrl());
        String title = driver.getTitle();
        Assert.assertTrue(title.contains("Example"), "Expected title to contain 'Example' but was: " + title);
    }

    @Test
    public void pageContainsMoreInformationLink() {
        driver.get(getTestPageUrl());
        boolean linkPresent = driver.findElements(By.linkText("More information...")).size() > 0;
        Assert.assertTrue(linkPresent, "Expected a 'More information...' link on the page");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
