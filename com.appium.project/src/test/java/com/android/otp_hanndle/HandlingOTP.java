package com.android.otp_hanndle;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.ArrayList;

import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class HandlingOTP {
	@Test
	public void handleOTP() throws MalformedURLException, InterruptedException {
		DesiredCapabilities dc = new DesiredCapabilities();
		dc.setCapability("appium:platformName", "android");
		dc.setCapability("appium:automationName", "uiautomator2");
		dc.setCapability("appium:deviceName", "vivo 1901");
		// dc.setCapability("appium:UDID", "emulator-5554");
		dc.setCapability("appium:UDID", "8X4D7HVC55GAMVB6");

		dc.setCapability("appium:autoGrantPermissions", true);
		dc.setCapability("appium:readNotification", true);

		dc.setCapability("appium:appPackage", "in.orangehealth.patient");
		dc.setCapability("appium:appActivity", ".MainActivity");

		URL u = new URL("http://127.0.0.1:4723");

		AndroidDriver driver = new AndroidDriver(u, dc);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));

		Thread.sleep(7000);
		driver.findElement(AppiumBy.xpath("//android.view.View")).click();
		Thread.sleep(2000);
		driver.findElement(AppiumBy.accessibilityId("mobile-number")).sendKeys("9535906151");
		driver.findElement(AppiumBy.xpath("//android.view.View")).click();
		
		driver.openNotifications();

		String otpMessage = driver.findElement(AppiumBy.xpath("//android.widget.TextView[contains(@text,'OTP')]"))
				.getText();
		System.out.println(otpMessage);
		String msg[] = otpMessage.split(" ");
		String otp;
		
		StringBuilder sb = new StringBuilder();

		for (String str : msg) {
			if (str.length() == 4) {
				for (int j = 0; j < 4; j++) {
					char ch = str.charAt(j);

					if (Character.isDigit(ch)) {
						System.out.print(ch);
						sb.append(ch);
					}
				}

				break;

			}

		}

		otp = new String(sb);
		otp.toCharArray();

		// String otp = otpMessage.replaceAll("\\D", "");
		// System.out.println(otp);

		driver.pressKey(new KeyEvent(AndroidKey.BACK));
		Thread.sleep(2000);
		// driver.findElement(AppiumBy.xpath("//android.view.ViewGroup[@resource-id='OTPInputView']")).sendKeys(sb);

		for (int i = 1; i <= sb.length(); i++) {

			driver.findElement(AppiumBy.xpath("(//android.widget.EditText[@resource-id=\"textInput\"])[" + i + "]"))
					.sendKeys(Character.toString(sb.charAt(i - 1)));
		}

		driver.findElement(AppiumBy.xpath("//android.view.View")).click();
		
	}
}
