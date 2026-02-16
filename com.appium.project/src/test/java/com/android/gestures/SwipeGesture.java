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

public class SwipeGesture {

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

		Thread.sleep(2000);
		driver.findElement(AppiumBy.id("com.davemorrissey.labs.subscaleview.sample:id/viewPagerGalleries")).click();
		WebElement img = driver.findElement(AppiumBy.id("com.davemorrissey.labs.subscaleview.sample:id/imageView"));

//		((JavascriptExecutor) driver).executeScript("mobile:swipeGesture",
//				ImmutableMap.of("elementId", ((RemoteWebElement) img).getId(), "direction", "left", "percent", "0.90"));

		((JavascriptExecutor) driver).executeScript("mobile:swipeGesture",
				ImmutableMap.of("elementId", ((RemoteWebElement) img).getId(), "direction", "left","left",107,"width",649,"top",877,"height",877, "percent", "0.90"));

		
	}

}
