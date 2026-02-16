package com.android.drivermethods;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.ScreenOrientation;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class ScreenOrientations {

	public static void main(String[] args) throws MalformedURLException {
		UiAutomator2Options op = new UiAutomator2Options();
		op.setPlatformName("android");
		op.setAutomationName("uiautomator2");
		op.setUdid("8X4D7HVC55GAMVB6");
		op.setDeviceName("vivo 1901");

		URL u = new URL("http://localhost:4723");
		AndroidDriver driver = new AndroidDriver(u, op);

		//driver.setSetting(Setting.AUTO_GRANT_PERMISSIONS, true);
		ScreenOrientation screen = driver.getOrientation();
		driver.rotate(screen.LANDSCAPE);
		driver.rotate(screen.PORTRAIT);
	}

}
