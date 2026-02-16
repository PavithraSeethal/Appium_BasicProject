package com.android.gestures;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebElement;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class DoubleClickGesture {
	public static void main(String[] args) throws MalformedURLException, InterruptedException {

		DesiredCapabilities dc = new DesiredCapabilities();
		dc.setCapability("platformName", "android");
		dc.setCapability("deviceName", "vivo 1901");
		dc.setCapability("udid", "8X4D7HVC55GAMVB6");
		dc.setCapability("automationName", "uiautomator2");

		dc.setCapability("ignoreHiddenApiPolicyError", true);
		dc.setCapability("autoGrantPermissions", true);
		dc.setCapability("noReset", true);

		
		dc.setCapability("appPackage", "com.davemorrissey.labs.subscaleview.sample");
		dc.setCapability("appActivity", ".MainActivity");

		URL u = new URL("http://localhost:4723");
		AppiumDriver driver=new AppiumDriver(u, dc);
		//AndroidDriver driver = new AndroidDriver(u, dc);

		// driver.findElement(AppiumBy.xpath("//android.widget.TextView[@content-desc=\"Scale
		// View Demo, 0notification(s)\"]")).click();
		//driver.activateApp("com.davemorrissey.labs.subscaleview.sample");
		Thread.sleep(3000);
		driver.findElement(AppiumBy.id("com.davemorrissey.labs.subscaleview.sample:id/imageDisplay")).click();
		Thread.sleep(2000);
		WebElement ele = driver.findElement(AppiumBy.id("com.davemorrissey.labs.subscaleview.sample:id/imageView"));

		((JavascriptExecutor) driver).executeScript("mobile: doubleClickGesture",
				ImmutableMap.of("elementId", ((RemoteWebElement) ele).getId()));
		Thread.sleep(2000);
		
		((JavascriptExecutor) driver).executeScript("mobile: doubleClickGesture",
				ImmutableMap.of("elementId", ((RemoteWebElement) ele).getId()));
		
		
		
		driver.quit();
	}
}
