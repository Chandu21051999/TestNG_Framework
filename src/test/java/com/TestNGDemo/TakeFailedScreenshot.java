package com.TestNGDemo;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TakeFailedScreenshot {

    WebDriver driver;

    @BeforeMethod
    public void setup(){
        WebDriverManager.chromedriver().setup();
        driver= new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.lambdatest.com/selenium-playground/");
    }
    @Test
    public void testSimpleformDemo(){
     driver.findElement(By.linkText("Simple Form Demo")).click();
     driver.findElement(By.xpath("//p[text()='Enter Message']//following-sibling::input[@id='user-message']")).sendKeys("Lambda test is awesome");

    }
}
