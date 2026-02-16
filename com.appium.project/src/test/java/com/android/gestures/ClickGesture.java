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

public class ClickGesture {

	public static void main(String[] args) throws MalformedURLException {
		DesiredCapabilities dc=new DesiredCapabilities();
		dc.setCapability("platformName", "android");
		dc.setCapability("deviceName", "vivo 1901");
		dc.setCapability("udid", "8X4D7HVC55GAMVB6");
		dc.setCapability("automationName", "uiautomator2");
		
		dc.setCapability("ignoreHiddenApiPolicyError", true);
		dc.setCapability("autoGrantPermissions", true);
		dc.setCapability("noReset", true);
		
		dc.setCapability("app", "C:\\Users\\Admin\\Downloads\\New Compressed (zipped) Folder (1)\\ApiDemos-debug.apk");
		
		URL u =new URL("http://localhost:4723");
		AppiumDriver driver=new AppiumDriver(u,dc);
		
		WebElement ele = driver.findElement(AppiumBy.accessibilityId("Access'ibility"));
		
		((JavascriptExecutor)driver).executeScript("mobile:clickGesture",ImmutableMap.of("elementId",((RemoteWebElement)ele).getId()));
		
	}

}
