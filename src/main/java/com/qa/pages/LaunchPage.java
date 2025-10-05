package com.qa.pages;

import org.openqa.selenium.By;

import com.qa.enums.WaitStrategy;
import com.qa.reports.ExtentLogger;
import com.qa.reports.ExtentManager;
import com.qa.reports.ExtentReport;

public final class LaunchPage extends BasePage{

	private final By usernNameTxtBox = By.xpath("//input[@name='username']");
	private final By passwordTxtBox = By.xpath("//input[@type='password' and @name='password']");
	private final By loginBtn = By.xpath("//button[@type='submit']");
	
	/* <------------------------------METHODS -----------------------------> */
	
	public void checkLogin(String name, String password) {
		sendKeys(usernNameTxtBox, name, WaitStrategy.CLICKABLE, "Username");
		sendKeys(passwordTxtBox, password, WaitStrategy.CLICKABLE, "Password");
		click(loginBtn, WaitStrategy.CLICKABLE, "Login Button");
		
	}
	
}
