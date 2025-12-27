package com.TestNGDemo;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class First_Automated_Test {

    WebDriver driver;

    @BeforeClass
    public void voidSetup(){
        WebDriverManager.chromedriver().setup();
        driver= new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.lambdatest.com/selenium-playground/");


    }
    @AfterClass
    public void tearDown(){
        driver.quit();
    }

    @Test
    public void testTableSortandSearch(){
      driver.findElement(By.linkText("Table Sort & Search")).click();
      driver.findElement(By.xpath("//div[@id='example_filter']//input[@type='search']")).sendKeys("A.Ramos22222223333333333333333333");

    }

    @Test
    public void testBoostrapDatepicker(){
     driver.findElement(By.linkText("Bootstrap Date Picker")).click();
     driver.findElement(By.id("birthday")).sendKeys("21/05/1999");
    }





}
