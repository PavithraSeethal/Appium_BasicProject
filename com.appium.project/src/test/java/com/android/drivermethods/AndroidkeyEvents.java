package com.android.drivermethods;

import java.net.MalformedURLException;
import java.net.URL;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.options.UiAutomator2Options;

public class AndroidkeyEvents {

	public static void main(String[] args) throws MalformedURLException, InterruptedException {
		UiAutomator2Options op=new UiAutomator2Options();
		op.setPlatformName("android");
		op.setAutomationName("uiautomator2");
		op.setDeviceName("vivo 1901");
		op.setUdid("8X4D7HVC55GAMVB6");
		
		URL u=new URL("http://localhost:4723");
		AndroidDriver driver=new AndroidDriver(u,op);
		
		//driver.pressKey(new KeyEvent(AndroidKey.CALCULATOR));
		
		driver.pressKey(new KeyEvent(AndroidKey.CALL));
		Thread.sleep(2000);		
		driver.pressKey(new KeyEvent(AndroidKey.BACK));
		Thread.sleep(2000);	
		driver.pressKey(new KeyEvent(AndroidKey.CALENDAR));
		Thread.sleep(2000);		
		driver.pressKey(new KeyEvent(AndroidKey.NOTIFICATION));
		Thread.sleep(2000);		
		driver.pressKey(new KeyEvent(AndroidKey.BACK));
		System.out.println("---End---");
		
		

	}

}
