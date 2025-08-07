package com.learn.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.annotations.Test;

import com.learn.driver.Driver;

public final class FinalLearn extends BaseTest {

	private FinalLearn() {
	}

	@Test
	public void test1() {    
		Driver.getDriver().findElement(By.name("q")).sendKeys("Automation",Keys.ENTER);
	}	

}
