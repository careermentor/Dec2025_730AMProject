package org.xyz.automation.saucedemo;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Webelement_List 
{

	@Test
	public void login_func() throws Exception
	{
		
		WebDriver driver = new EdgeDriver();  //launch edge browser
		driver.get("https://www.saucedemo.com/");
		
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(600));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		
		driver.manage().window().maximize();
		
		driver.findElement(By.id("user-name")).sendKeys("standard_user"); //default
		
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		
		driver.findElement(By.cssSelector("[type='submit']")).click();
		
		//Thread.sleep(2000);
		
		//WebElement SBK = driver.findElement(By.xpath("//div[text()='Sauce Labs Backpack']"));
		//SBK.click();
		
		
		List<WebElement> list_prod = driver.findElements(By.cssSelector("[class='inventory_item_name ']"));
		
		System.out.println(list_prod.size());
		
		for(WebElement list:list_prod)
		{
			System.out.println(list.getText());
		}
		
		list_prod.get(4).click();  //5th product
		
		//System.out.println(list_prod.get(5).getText());
		
		
		
		
	}
}
