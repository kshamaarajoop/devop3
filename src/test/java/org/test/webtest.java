package org.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.firefox.FirefoxOptions;

import static org.testng.Assert.assertTrue;
public class webtest {
    private static WebDriver driver;

    @BeforeTest
    public static void openBrowser() throws InterruptedException{
        FirefoxOptions options=new FirefoxOptions();
        options.setBinary("/snap/firefox/current/usr/lib/firefox/firefox");
        driver = new FirefoxDriver(options);
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.get("https://kshamaarajoop.github.io/devop2/");

    }
    @Test
    public static void titleValidationTest(){
        String actualTitle=driver.getTitle();
        String expectedTitle="Login";
        Assert.assertEquals(actualTitle,expectedTitle);
        assertTrue(true,"Login");
    }
    @AfterTest
    public static void closeBrowser() throws InterruptedException{
        Thread.sleep(5000);
        driver.quit();
    }
}
