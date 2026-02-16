package com.appium.project;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class UnlockDevice {

	public static void main(String[] args) throws MalformedURLException {
		UiAutomator2Options op=new UiAutomator2Options();
		op.setPlatformName("android");
		op.setAutomationName("uiautomator2");
		op.setDeviceName("vivo 1901");
		op.setUdid("8X4D7HVC55GAMVB6");
		
		op.setUnlockType("pin");
		op.setUnlockKey("2825");
		
		URL u=new URL("http://127.0.0.1:4723");
		
		AndroidDriver driver=new AndroidDriver(u,op);
		
		
	}

}
