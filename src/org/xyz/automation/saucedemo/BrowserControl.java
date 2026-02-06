package org.xyz.automation.saucedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class BrowserControl
{

	@Test
	public void login_func() throws Exception
	{
		//WebDriver driver = new ChromeDriver();  //launch chrome browser
		WebDriver driver = new EdgeDriver();  //launch edge browser
		
		driver.manage().window().maximize();
		
		driver.get("https://www.google.com/");
		
		Thread.sleep(5000);  //fixed wait
		
		driver.get("https://www.saucedemo.com/");  //wait to load this page upto 60 secs
		
		Thread.sleep(5000);
		
		driver.navigate().back();
		
		Thread.sleep(5000);
		
		driver.navigate().forward();
		
		Thread.sleep(5000);
		
		driver.navigate().refresh();
		
		Thread.sleep(5000);
		
		driver.navigate().to("https://www.facebook.com/");
		
		driver.close();  //current window
		
		driver.quit();  //all the windows
		
	}
	
}
