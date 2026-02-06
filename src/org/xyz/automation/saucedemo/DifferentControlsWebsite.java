package org.xyz.automation.saucedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DifferentControlsWebsite
{
	
	WebDriver driver;
	
	@BeforeMethod
	public void launchBrowser()
	{
		driver = new ChromeDriver();  //launch chrome browser
		//WebDriver driver = new EdgeDriver();  //launch edge browser
		driver.get("https://www.facebook.com/");
		
		driver.manage().window().maximize();
	}
	
	@AfterMethod
	public void closeBrowser()
	{
		//driver.close();
		
	}
	

	@Test(enabled=false)
	public void login_func() throws Exception
	{
		driver.findElement(By.id("email")).sendKeys("your_email");
        driver.findElement(By.id("pass")).sendKeys("your_password");
        driver.findElement(By.name("login")).click();
		
	}
	
	@Test
	public void signup_func() throws Exception
	{
		driver.findElement(By.xpath("//a[text()='Create new account']")).click();
		
		driver.findElement(By.name("firstname")).sendKeys("John");
        driver.findElement(By.name("lastname")).sendKeys("Doe");
        
        Select day = new Select(driver.findElement(By.name("birthday_day")));
       //day.selectByIndex(4);  //5
      //day.selectByValue("7");  //7
        day.selectByVisibleText("9");  //9
      //day.selectByContainsVisibleText("6");//6
      
      //day.deselectAll();
        
        
        Select month = new Select(driver.findElement(By.name("birthday_month")));
        month.selectByVisibleText("Dec");
        
        Select year = new Select(driver.findElement(By.name("birthday_year")));
        year.selectByVisibleText("2015");
        
        driver.findElement(By.xpath("//label[text()='Male']")).click();
       
	}
	
}
