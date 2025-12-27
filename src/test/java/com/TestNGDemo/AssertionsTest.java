package com.TestNGDemo;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AssertionsTest {

    WebDriver driver;

    @BeforeMethod
    public void SetUp(){
        WebDriverManager.chromedriver().setup();
        driver= new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://www.lambdatest.com/selenium-playground/");
    }

    @Test
    public void testsinglecheckbox(){
        driver.findElement(By.linkText("Checkbox Demo")).click();
        driver.findElement(By.id("isAgeSelected")).click();
       String actualmessage= driver.findElement(By.id("txtAge")).getText();
        Assert.assertTrue(actualmessage.contains("Success"),
                "\n Message Does Not contain success");

    }

}
