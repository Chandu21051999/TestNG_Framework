package com.TestNGDemo;

import org.testng.annotations.*;

public class ConfigurationAnnations_1_Datepicker {

    @Test(groups="Smoke")
    public void test1_BoostrapDatePicker(){
        System.out.println("     (5) Test Method 1: Boostrap Date Picker");
    }

    @Test(groups={"regression","e2e"})
    public void test2_JQueryDatePicker(){
        System.out.println("     (5) Test Method 2: JQuery Date picker");
    }
    @BeforeMethod
    public void beforeMethod(){
        System.out.println("    (4) Execute before each test method");
    }
    @AfterMethod
    public void afterMethod(){
        System.out.println("    (4) Execute after each test method");
    }
    @BeforeClass
    public void beforeClass(){
        System.out.println("   (3) Execute before class :Date picker");
    }
    @AfterClass
    public void AfterClass(){
        System.out.println("   (3) Execute After class:Date picker");
    }
}
