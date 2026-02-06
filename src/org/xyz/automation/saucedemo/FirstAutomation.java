package org.xyz.automation.saucedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class FirstAutomation
{

	@Test
	public void login_func() throws Exception
	{
		//WebDriver driver = new ChromeDriver();  //launch chrome browser
		WebDriver driver = new EdgeDriver();  //launch edge browser
		driver.get("https://www.saucedemo.com/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.id("user-name")).sendKeys("standard_user"); //default
		
		
		//driver.findElement(By.id("user-name")).clear();
		
		//driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
		
		
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		
		driver.findElement(By.cssSelector("[type='submit']")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//div[text()='Sauce Labs Backpack']")).click();
		
		//driver.close();
	}
	
}
