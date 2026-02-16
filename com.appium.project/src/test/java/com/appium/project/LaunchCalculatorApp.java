package com.appium.project;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class LaunchCalculatorApp {

	public static void main(String[] args) throws MalformedURLException {
		DesiredCapabilities dc=new DesiredCapabilities();
		dc.setCapability("appium:platformName", "android");
		dc.setCapability("appium:automationName", "uiautomator2");
		dc.setCapability("appium:deviceName", "vivo 1901");
		//dc.setCapability("appium:UDID", "emulator-5554");
		dc.setCapability("appium:UDID", "8X4D7HVC55GAMVB6");
		
		
		dc.setCapability("appium:ignoreHiddenApiPolicyError", true);
		dc.setCapability("appium:autoGrantPermissions", true);
		dc.setCapability("appium:noReset", true);
			
		dc.setCapability("appium:appPackage","com.android.bbkcalculator");
		dc.setCapability("appium:appActivity", ".Calculator");
		
		URL u = new URL("http://127.0.0.1:4723");
		
		
		AppiumDriver driver = new AppiumDriver(u,dc);
		System.out.println("App Opened");
		
		driver.findElement(AppiumBy.accessibilityId("2")).click();
		driver.findElement(AppiumBy.id("com.android.bbkcalculator:id/plus")).click();
		driver.findElement(AppiumBy.accessibilityId("2")).click();
		String plus = driver.findElement(AppiumBy.id("com.android.bbkcalculator:id/input_edit")).getText()+"="+driver.findElement(AppiumBy.accessibilityId("4")).getText();;
		
		System.out.println(plus);
		

	}

}
