package com.android.drivermethods;

import java.net.MalformedURLException;
import java.net.URL;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class InstallAndUninstallApp {

	public static void main(String[] args) throws MalformedURLException {
		UiAutomator2Options op=new UiAutomator2Options();
		op.setPlatformName("android");
		op.setAutomationName("uiautomator2");
		op.setUdid("8X4D7HVC55GAMVB6");
		op.setDeviceName("vivo 1901");
		
		URL u =new URL("http://localhost:4723");
		AndroidDriver driver=new AndroidDriver(u,op);
		
		//install app
		driver.installApp("C:\\Users\\Admin\\Downloads\\New Compressed (zipped) Folder (1)\\ApiDemos-debug.apk");
		System.out.println("installed");
		//launch app
		driver.activateApp("io.appium.android.apis");
		System.out.println("launched");
		//close app
		driver.terminateApp("io.appium.android.apis");
		System.out.println("terminated");
		//uninstall app
		driver.removeApp("io.appium.android.apis");
		System.out.println("uninstalled");
		
		
	}

}
