package com.android.drivermethods;

import java.net.MalformedURLException;
import java.net.URL;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class Contexthandle {

	public static void main(String[] args) throws MalformedURLException {
		UiAutomator2Options op=new UiAutomator2Options();
		op.setPlatformName("android");
		op.setAutomationName("uiautomator2");
		op.setDeviceName("vivo 1901");
		op.setUdid("8X4D7HVC55GAMVB6");
		
		URL u=new URL("http://127.0.0.1:4723");
		
		AndroidDriver driver=new AndroidDriver(u,op);
		
		
	}

}
