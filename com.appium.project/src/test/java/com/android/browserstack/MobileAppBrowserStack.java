package com.android.browserstack;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class MobileAppBrowserStack {
		  
		   
		   @Test
		   public void mobileApp() throws MalformedURLException, InterruptedException {
			   String username="pavithraseethal_g2TJjN";
			   String accesskey="ARyYwq9B7qAKCxmYUr9t";
			   String url="https://"+username+":"+accesskey+"@hub-cloud.browserstack.com/wd/hub";
			   
			   DesiredCapabilities capabilities = new DesiredCapabilities();
			   HashMap<String, Object> bstackOptions = new HashMap<String, Object>();
			  
			   bstackOptions.put("projectName", "ApiDemos");
			   bstackOptions.put("buildName", "1.1.1");
			   bstackOptions.put("sessionName", "LoginTest");
			   //bstackOptions.put("local", "true");
			   bstackOptions.put("debug", "true");
			   bstackOptions.put("networkLogs", "true");
			   bstackOptions.put("appProfiling", "true");
			   capabilities.setCapability("platformName", "android");
			   capabilities.setCapability("appium:platformVersion", "12.0");
			   capabilities.setCapability("appium:deviceName", "Samsung Galaxy S22 Ultra");
			   capabilities.setCapability("appium:app", "bs://32d2adc11fe5af09a68110980c26cf5f545355bf");
			   capabilities.setCapability("appium:automationName", "UIAutomator2");
			   capabilities.setCapability("bstack:options", bstackOptions);
			   
			     URL u=new URL(url);
				AppiumDriver driver=new AppiumDriver(u,capabilities);
				
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
				
				driver.findElement(AppiumBy.xpath("//android.widget.TextView[@content-desc=\"Views\"]")).click();
				driver.findElement(AppiumBy.xpath("//android.widget.TextView[@content-desc=\"Animation\"]")).click();
                driver.findElement(AppiumBy.xpath("//android.widget.TextView[@content-desc=\"Push\"]")).click();
                
                driver.close();
		   }
}
