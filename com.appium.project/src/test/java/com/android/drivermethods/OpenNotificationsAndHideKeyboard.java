package com.android.drivermethods;

import java.net.MalformedURLException;
import java.net.URL;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class OpenNotificationsAndHideKeyboard {

	public static void main(String[] args) throws MalformedURLException, InterruptedException {
		UiAutomator2Options op = new UiAutomator2Options();
		op.setPlatformName("android");
		op.setAutomationName("uiautomator2");
		op.setUdid("8X4D7HVC55GAMVB6");
		op.setDeviceName("vivo 1901");

		op.setAppPackage("com.androidsample.generalstore");
		op.setAppActivity(".MainActivity");

		URL u = new URL("http://localhost:4723");
		AndroidDriver driver = new AndroidDriver(u, op);

		// driver.openNotifications();

		driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/nameField")).sendKeys("Pavithra");
		Thread.sleep(3000);
		driver.hideKeyboard();
		driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/btnLetsShop")).click();

	}

}
