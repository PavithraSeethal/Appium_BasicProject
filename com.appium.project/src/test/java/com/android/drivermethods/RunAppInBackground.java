package com.android.drivermethods;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.appmanagement.ApplicationState;

public class RunAppInBackground {

	public static void main(String[] args) throws MalformedURLException {
		UiAutomator2Options op = new UiAutomator2Options();
		op.setPlatformName("android");
		op.setAutomationName("uiautomator2");
		op.setUdid("8X4D7HVC55GAMVB6");
		op.setDeviceName("vivo 1901");

		op.setAppPackage("io.appium.android.apis");
		op.setAppActivity("io.appium.android.apis.ApiDemos");

		URL u = new URL("http://localhost:4723");
		AndroidDriver driver = new AndroidDriver(u, op);

		driver.runAppInBackground(Duration.ofSeconds(60));
		ApplicationState status = driver.queryAppState("io.appium.android.apis");
		System.out.println(status);

	}

}
