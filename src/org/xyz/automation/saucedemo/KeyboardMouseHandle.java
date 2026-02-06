package org.xyz.automation.saucedemo;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class KeyboardMouseHandle 
{

	@Test
	public void handleFrames() throws Exception
	{
		WebDriver driver = new EdgeDriver(); 
		
		//ctrl+shift+o  to import all the respective class
		
		driver.get("https://demoqa.com/frames");
		
		System.out.println(driver.findElement(By.xpath("//h1[text()='Frames']")).getText());
		
		
		driver.switchTo().frame("frame1");
		
		System.out.println(driver.findElement(By.xpath("//h1[text()='This is a sample page']")).getText());
		
		driver.switchTo().defaultContent();
		
		CaptureScreenshot.testresult(driver,"handleFrames");
		
	}
	
	@Test(enabled=true)
	public void handleAlerts() throws Exception
	{
		WebDriver driver = new EdgeDriver(); 
		
		//ctrl+shift+o  to import all the respective class
		
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		
		CaptureScreenshot.testresult(driver,"handleAlerts_1");
		
		driver.findElement(By.className("signin-btn")).click();
		
		Thread.sleep(5000);
		
		driver.switchTo().alert().accept();
		
		CaptureScreenshot.testresult(driver,"handleAlerts_2");
	
	}
	
	@Test(enabled=false)
	public void handleMouse() throws Exception
	{
		WebDriver driver = new EdgeDriver(); 
		
		//ctrl+shift+o  to import all the respective class
		
		driver.get("https://www.mphasis.com/home.html");
		
				
		Actions act = new Actions(driver);
		
		//act.click(driver.findElement(By.xpath("//a[text()='Our Approach']"))).perform();
		
		act.moveToElement(driver.findElement(By.xpath("//a[text()='Industries']"))).perform();
		
		//act.click(driver.findElement(By.xpath("//span[contains(text(),'HealthCare')]"))).perform();
		
		act.keyDown(Keys.CONTROL).click(driver.findElement(By.xpath("//span[contains(text(),'HealthCare')]"))).keyUp(Keys.CONTROL).perform();
		
		Set<String> windows_id = driver.getWindowHandles();
		System.out.println(windows_id);
		
		Iterator<String> itr = windows_id.iterator();
		String win1 = itr.next();
		String win2 = itr.next();
		//String test = itr.next();
		
		driver.switchTo().window(win2);
		Thread.sleep(5000);
		driver.switchTo().window(win1);
	
	}
	
	@Test(enabled=false)
	public void handleKeyboard() throws Exception
	{
		WebDriver driver = new EdgeDriver(); 
		
		//ctrl+shift+o  to import all the respective class
		
		driver.get("https://www.facebook.com/");
		
				
		Actions act = new Actions(driver);
		
		act.sendKeys(Keys.PAGE_DOWN).perform();
		
		//act.sendKeys("user1@gmail.com").perform();
		
		//Thread.sleep(5000);
		
		//act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(Keys.BACK_SPACE).perform();
		
		//act.sendKeys(Keys.TAB).perform();
		
		//.sendKeys("abc2345").perform();
		
		//act.sendKeys(Keys.ENTER).perform();
		
		
		
	}
	
}
