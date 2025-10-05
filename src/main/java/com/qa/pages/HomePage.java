package com.qa.pages;

import org.openqa.selenium.By;

public final class HomePage extends BasePage{

	private final By dashboardElement = By.xpath("//h6[text()='Dashboard']");
	
	
	public boolean isDashboardElementDisplayed() {
		return isElementDisplayed(dashboardElement);
	}
}
