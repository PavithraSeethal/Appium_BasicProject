package com.android.gestures;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebElement;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class PinchOpenPinchCloseGesture {

	public static void main(String[] args) throws MalformedURLException, InterruptedException {
		DesiredCapabilities dc = new DesiredCapabilities();
		dc.setCapability("platformName", "android");
		dc.setCapability("automationName", "uiautomator2");
		dc.setCapability("udid", "8X4D7HVC55GAMVB6");

		dc.setCapability("appPackage", "com.davemorrissey.labs.subscaleview.sample");
		dc.setCapability("appActivity", ".MainActivity");

		URL u = new URL("http://localhost:4723");

		AndroidDriver driver = new AndroidDriver(u, dc);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.findElement(AppiumBy.id("com.davemorrissey.labs.subscaleview.sample:id/basicFeatures")).click();
		WebElement ele = driver.findElement(AppiumBy.xpath(
				"//android.view.View[@resource-id=\"com.davemorrissey.labs.subscaleview.sample:id/imageView\"]"));
        
		//Zoomin
		((JavascriptExecutor) driver).executeScript("mobile:pinchOpenGesture",
				ImmutableMap.of("elementId", ((RemoteWebElement) ele).getId(), "percent", 0.75));
       
		 Thread.sleep(2000);
		 //Zoomout
		((JavascriptExecutor) driver).executeScript("mobile:pinchCloseGesture",
				ImmutableMap.of("elementId", ((RemoteWebElement) ele).getId(), "percent", 0.75));

	}

}
