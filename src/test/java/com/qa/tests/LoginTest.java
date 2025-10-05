package com.qa.tests;
import org.testng.annotations.Test;

import com.qa.pages.LaunchPage;

public final class LoginTest extends BaseTest {
	
	private LoginTest() {

	}

	@Test
	public void test() {
		LaunchPage mPage = new LaunchPage();
		mPage.checkLogin("Admin", "admin123");
	}
	

}
