package com.qa.tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.qa.driver.Driver;
import com.qa.driver.DriverManager;
import com.qa.reports.ExtentReport;

public class BaseTest {

	protected BaseTest() { // Only for same package classes and child classes outside package

	}

	
	@BeforeMethod
	protected void setUp() throws Exception {
		Driver.initDriver();
	}

	@AfterMethod
	protected void tearDown() {
		Driver.quitDriver();
	}
	
	protected void verifyPageTitle(String expTitle) {
		Assert.assertEquals(DriverManager.getDriver().getTitle().trim(), expTitle, "Title Mismatch!!");
	}
}
