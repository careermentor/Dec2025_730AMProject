package org.xyz.automation.saucedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class LearnCalendar
{

	@Test(enabled=false)
	public void text_calendar() throws Exception
	{
		//WebDriver driver = new ChromeDriver();  //launch chrome browser
		WebDriver driver = new EdgeDriver();  //launch edge browser
		
		driver.manage().window().maximize();
		
		driver.get("https://practice-automation.com/calendars/");
		
		driver.findElement(By.xpath("//input[contains(@name,'selectorenteradate')]")).sendKeys("2008-04-15");
		
		
		
		driver.findElement(By.xpath("//button[text()='15']")).click();
		
				
	}
	
	
	@Test
	public void icon_calendar() throws Exception
	{
		WebDriver driver = new ChromeDriver();  //launch chrome browser
		//WebDriver driver = new EdgeDriver();  //launch edge browser
		
		driver.manage().window().maximize();
		
		driver.get("https://www.agoda.com/");
		
		driver.findElement(By.cssSelector("[data-selenium='checkInBox']")).click();
		
		Thread.sleep(5000);
		
		driver.findElement(By.cssSelector("[aria-label='Thu Feb 05 2026 ']")).click();
		
		Thread.sleep(5000);
		
		driver.findElement(By.cssSelector("[aria-label='Fri Feb 06 2026 ']")).click();
		
		/*
		driver.get("https://www.makemytrip.com/");
		
		Thread.sleep(5000);
		
		driver.findElement(By.className("commonModal__close")).click();
		
		driver.findElement(By.id("departure")).click();
		
		Thread.sleep(5000);
		
		driver.findElement(By.cssSelector("[aria-label='Wed Jan 28 2026']")).click();
		*/
		
	}
	
	
}
