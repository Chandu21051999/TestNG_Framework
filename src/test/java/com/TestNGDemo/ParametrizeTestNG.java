package com.TestNGDemo;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParametrizeTestNG {
    WebDriver driver;

    @Parameters({"URL"})
    @BeforeClass
    public void setUp(String url){
        WebDriverManager.chromedriver().setup();
        driver= new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(url);

        //step_1 Load the AUT
      //step_2 click on downloadlink
      //step3 Enter Data
      //step 4: Click the generate file button
                //step 5 click the download link
    }
    @Test
    @Parameters({"Task" ,"Result"})
    public void testfiledownload(String task ,String result){

        //step_2 click on downloadlink
        driver.findElement(By.linkText("File Download")).click();

        //step3 Enter Data
        driver.findElement(By.id("textbox")).sendKeys(task + " Execution: " + testResult);
        //step 4: Click the generate file button
        driver.findElement(By.id("create")).click();

        //step 5 click the download link
        driver.findElement(By.id("link-to-download")).click();


    }
    @AfterClass
    public void tearDown() throws InterruptedException {
        Thread.sleep(2000);
 driver.quit();

    }
}

