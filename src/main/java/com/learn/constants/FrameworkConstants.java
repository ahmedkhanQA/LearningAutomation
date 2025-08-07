package com.learn.constants;

public final class FrameworkConstants {
// class is final so that no other class can extend the current class
	
	private FrameworkConstants() { 
//All the members are static, hence declared private constructor so that no other class can create objects of the current class.		
	}
	
	private static final String chromedriverpath=System.getProperty("user.dir")+"/src/test/resources/executables/chromedriver.exe";

	public static String getChromeDriverPath() {
		return chromedriverpath;
	}

}
