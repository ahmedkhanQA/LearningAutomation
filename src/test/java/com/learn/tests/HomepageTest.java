package com.learn.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.annotations.Test;

import com.learn.driver.Driver;

public final class HomepageTest extends BaseTest {

	private HomepageTest() {		
	}

	@Test
	public void test2() {    
		Driver.getDriver().findElement(By.name("q")).sendKeys("Selenium",Keys.ENTER);
	}

}
