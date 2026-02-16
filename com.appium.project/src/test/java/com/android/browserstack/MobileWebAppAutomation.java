package com.android.browserstack;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class MobileWebAppAutomation {
@Test
public void mobileweb() throws MalformedURLException {
	   String username="pavithraseethal_g2TJjN";
	   String accesskey="ARyYwq9B7qAKCxmYUr9t";
	   String url="https://"+username+":"+accesskey+"@hub-cloud.browserstack.com/wd/hub";
	   
	   DesiredCapabilities dc=new DesiredCapabilities();
	   HashMap<String, Object> bstackOptions = new HashMap<String, Object>();
	   bstackOptions.put("browserName", "chrome");
	   bstackOptions.put("realMobile", true);
	   bstackOptions.put("deviceName", "Samsung Galaxy S25");
	   bstackOptions.put("osVersion", "15.0");
	   dc.setCapability("bstack:options", bstackOptions);
	   
	   WebDriver driver=new RemoteWebDriver(new URL(url),dc);
	   
	   driver.get("https://www.wikipedia.org/");
	   System.out.println(driver.getTitle());
	      
}
}
