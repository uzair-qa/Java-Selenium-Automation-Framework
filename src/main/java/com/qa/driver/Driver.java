package com.qa.driver;

import java.util.Objects;

import org.openqa.selenium.WebDriver;import org.openqa.selenium.bidi.module.Browser;
import org.openqa.selenium.chrome.ChromeDriver;

import com.qa.enums.ConfigProperties;
import com.qa.utils.PropertyUtils;

import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * Driver class is responsible for initializing and managing the WebDriver instance.
 * <p>
 * This class follows a utility design with static methods to handle driver
 * lifecycle operations such as initialization and termination.
 * It ensures only one instance of WebDriver is created per thread.
 * </p>
 * 
 * <p><b>Usage Example:</b></p>
 * <pre> 
 *     Driver.initDriver();
 *     // Perform test steps using DriverManager.getDriver()
 *     Driver.quitDriver();
 * </pre>
 * 
 * @author Uzair Khan
 * @version 1.0
 */

public final class Driver {
	
	private Driver() {
		
	}

	public static void initDriver() throws Exception {
		if (Objects.isNull(DriverManager.getDriver())) {
			WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();

			DriverManager.setDriver(driver);
			DriverManager.getDriver().get(PropertyUtils.get(ConfigProperties.URL));
		}
	}

	public static void quitDriver() {
		if (Objects.nonNull(DriverManager.getDriver())) {
			DriverManager.getDriver().quit();
			DriverManager.unload();
		}
	}
}
