package com.qa.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.pages.HomePage;
import com.qa.pages.LaunchPage;
import com.qa.reports.ExtentManager;
import com.qa.reports.ExtentReport;

public final class DataProviderLoginTest extends BaseTest{

	private DataProviderLoginTest() {
		
	}
	
	@Test(dataProvider = "LoginTestDataProvider")
	public void loginTestWithDataProvider(String username, String password) {
		
		
		
		LaunchPage launchPage = new LaunchPage();
		launchPage.checkLogin(username, password);
		
		HomePage homePage = new HomePage();
		Assert.assertTrue(homePage.isDashboardElementDisplayed(), 
				"Login failed: Dashboard element not displayed for user: " + username);
	}
	
	
	@DataProvider(name = "LoginTestDataProvider", parallel = true)
	public Object[][] getData() {
		
		return new Object[][] {
			{"Admin", "admin123"},
			{"Adminn", "admin123"}
				/*
				 * {"admin1", "admin890"}, , {"admin1", "admin890"}
				 */
		};
	}
	
}
