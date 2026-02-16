package com.android.browserstack;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class WebAppautomationBrowserStack {

	@Test
	public void web() throws MalformedURLException {
	
   String username="pavithraseethal_g2TJjN";
   String accesskey="ARyYwq9B7qAKCxmYUr9t";
   String url="https://"+username+":"+accesskey+"@hub-cloud.browserstack.com/wd/hub";
   
   DesiredCapabilities capabilities=new DesiredCapabilities();
   capabilities.setCapability("appium:os", "windows");
   capabilities.setCapability("appium:osVersion", "9");
   capabilities.setCapability("browserName", "chrome");
   capabilities.setCapability("browserVersion", "144");
   
   WebDriver driver=new RemoteWebDriver(new URL(url),capabilities);
   
   driver.get("https://en.wikipedia.org/");
   System.out.println(driver.getTitle());
   driver.get("https://www.flipkart.com/");
   
   if(driver!=null)
   driver.quit();
	}

}
