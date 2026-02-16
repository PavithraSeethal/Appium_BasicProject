package com.android.gestures;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.Assert;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class LongClickGesture {
  public static void main(String[] args) throws MalformedURLException, InterruptedException {
	  DesiredCapabilities dc = new DesiredCapabilities();
		dc.setCapability("platformName", "android");
		dc.setCapability("deviceName", "vivo 1901");
		dc.setCapability("udid", "8X4D7HVC55GAMVB6");
		dc.setCapability("automationName", "uiautomator2");

//		dc.setCapability("ignoreHiddenApiPolicyError", true);
//		dc.setCapability("autoGrantPermissions", true);
//		dc.setCapability("noReset", true);
		
		dc.setCapability("appPackage", "io.appium.android.apis");
		dc.setCapability("appActivity", "io.appium.android.apis.ApiDemos");
		
		URL u=new URL("http://localhost:4723");
		AppiumDriver driver=new AppiumDriver(u,dc);
		
		Thread.sleep(3000);
		driver.findElement(AppiumBy.accessibilityId("Views")).click();
		driver.findElement(AppiumBy.accessibilityId("Expandable Lists")).click();
		driver.findElement(AppiumBy.accessibilityId("1. Custom Adapter")).click();
		WebElement ele = driver.findElement(AppiumBy.xpath("//android.widget.TextView[@text=\"People Names\"]"));
		
		((JavascriptExecutor) driver).executeScript("mobile: longClickGesture",
				ImmutableMap.of("elementId", ((RemoteWebElement) ele).getId()));
		
		String actText = driver.findElement(AppiumBy.xpath("//android.widget.TextView[@resource-id=\"android:id/title\" and @text=\"Sample menu\"]")).getText();
		String excpectedText = "Sample menu";
		Assert.assertEquals(actText, excpectedText);
		System.out.println("Verified");
}
}
