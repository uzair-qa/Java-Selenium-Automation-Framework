package com.qa.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qa.constants.FrameworkConstant;
import com.qa.driver.DriverManager;
import com.qa.enums.WaitStrategy;
import com.qa.factories.ExplicitWaitFactory;
import com.qa.reports.ExtentLogger;

public class BasePage {

	protected void click(By by, WaitStrategy waitStrategy,  String elementName) {

		WebElement element = ExplicitWaitFactory.performExplicitWait(waitStrategy, by);
		element.click();
		try {
			ExtentLogger.pass(elementName+" Clicked", true);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	protected void sendKeys(By by, String value, WaitStrategy waitStrategy, String elementName) {
		WebElement element = ExplicitWaitFactory.performExplicitWait(waitStrategy, by);
		element.sendKeys(value);
		try {
			ExtentLogger.pass(value+" is entered successfully in "+elementName, true);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	protected String getPageTitle() {
		return DriverManager.getDriver().getTitle();
	}

	/* Methods for Actions */
	
	// keeping it private
	private void explicitelyWaitForElementToBeClickable(By by) {
		new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(FrameworkConstant.getExplicitwait()))
				.until(ExpectedConditions.elementToBeClickable(by));
	}
	
	/* Methods for Validation of Elements */
	protected boolean isElementDisplayed(By locator) {
	    try {
	        WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(FrameworkConstant.getExplicitwait()));
	        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	        return element.isDisplayed();
	    } catch (Exception e) {
	        return false;
	    }
	}
	
	
}
