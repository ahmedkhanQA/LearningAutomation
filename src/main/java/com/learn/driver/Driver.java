package com.learn.driver;

import java.util.Objects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.learn.constants.FrameworkConstants;

public class Driver {

	private static WebDriver driver;

	private static ThreadLocal<WebDriver> dr= new ThreadLocal<WebDriver>();

	public static WebDriver getDriver() {
		return dr.get();
	}
	public static void setDriver(WebDriver driverref) {
		dr.set(driverref);
	}

	public static void unload() {
		dr.remove();
	}
	public static void initDriver() {
		if(Objects.isNull(driver)) {
			//System.setProperty("webdriver.chrome.driver",FrameworkConstants.getChromeDriverPath());
			driver =new ChromeDriver();//ctrl+Shift+O
			setDriver(driver);
			getDriver().get("https://www.google.com");
			
		}
	}

	public static void quitDriver() {
		if(Objects.nonNull(getDriver())) {
			getDriver().quit();
			unload();
		}
	}
}
