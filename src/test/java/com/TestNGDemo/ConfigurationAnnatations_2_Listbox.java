package com.TestNGDemo;

import org.testng.annotations.*;

@Test(groups="Smoke")
public class ConfigurationAnnatations_2_Listbox {

//Clas level test methods so add @Test in Above class
    @BeforeMethod
    public void beforeMethod(){
        System.out.println("    (4) Execute before each test method:@BeforeMethod");
    }
    @AfterMethod
    public void afterMethod(){
        System.out.println("    (4) Execute after each test method:@AfterMethod");
    }
    @BeforeClass
    public void beforeClass(){
        System.out.println("   (3) Execute before class :List Box:@Beforeclass");
    }
    @AfterClass
    public void AfterClass(){
        System.out.println("   (3) Execute After class:List Box:@AfterClass");
    }
     public void test3_BoostrapListBox(){
        System.out.println("     (5) Test Method 3: List Box");
    }

     public void test4_JQueryListBox(){
        System.out.println("     (5) Test Method 4: List Box");
    }
    @BeforeTest
    public void beforeTest(){
        System.out.println("  (2) Execute before each test:@BeforeTest ");
    }
    @AfterTest
    public void afterTest(){
        System.out.println("  (2) Execute after each test:@AfterTest ");
    }
    @BeforeSuite
    public void beforeSuite(){
        System.out.println(" (1) Execute before suite :@BeforeSuite");
    }
    @AfterSuite
    public void afterSuite(){
        System.out.println(" (1) Execute after suite:@AfterSuite");
    }

    @BeforeGroups(groups = {"regression" ,"Smoke"})
    public void beforeGroups(){
        System.out.println("Execute before group:");
    }

    @AfterGroups(groups = {"regression" ,"Smoke"})
    public void afterGroup(){
        System.out.println("Execute After group:");
    }

}
