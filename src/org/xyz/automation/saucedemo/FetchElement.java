package org.xyz.automation.saucedemo;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FetchElement 
{

	@Test
	public void isSelectedCheckbox() throws Exception
	{
		
		WebDriver driver = new EdgeDriver();  //launch edge browser
		
		driver.manage().window().maximize();
		
		String exp_url = "https://mail.rediff.com/cgi-bin/login.cgi";
		
		
		//driver.manage().timeouts().pageLoadTimeout(Duration.ofMinutes(5));
		
		driver.get(exp_url);
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(600));
		
		System.out.println(driver.findElement(By.id("remember")).isSelected());
		
		driver.findElement(By.id("remember")).click();
		
		System.out.println(driver.findElement(By.id("remember")).isSelected());
		
		driver.findElement(By.className("signin-btn")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.alertIsPresent());
		
		wait.until(ExpectedConditions.textToBePresentInElement(driver.findElement(By.name("state")), "Florida"));
		
		
		driver.switchTo().alert().accept();
	
	}
	
	@Test(enabled=false)
	public void browser_information() throws Exception
	{
		
		WebDriver driver = new EdgeDriver();  //launch edge browser
		
		driver.manage().window().maximize();
		
		String exp_url = "https://www.facebook.com/";
		
		driver.get(exp_url);
		
		String act_url = driver.getCurrentUrl();
		
		Assert.assertEquals(act_url, exp_url);
		
		//String exp_loginTitle = "Facebook – log in or sign up";
		//String act_loginTitle = driver.getTitle();
		
		//Assert.assertEquals(act_loginTitle, exp_loginTitle);
		
		Assert.assertEquals(driver.getTitle(), "Facebook – log in or sign up");
		
		String exp_username_placeholder = "Email address or phone number";
		String act_username = driver.findElement(By.id("email")).getAttribute("placeholder");
		
		Assert.assertEquals(act_username, exp_username_placeholder);
		
		String exp_login_button = "Log in";
		
		String act_login_button = driver.findElement(By.name("login")).getText();
		
		Assert.assertEquals(act_login_button, exp_login_button);
		
		System.out.println(driver.findElement(By.name("login")).getLocation());
		
		//System.out.println(driver.getPageSource());
		
		System.out.println(driver.findElement(By.name("login")).isDisplayed());
		
		System.out.println(driver.findElement(By.name("login")).isEnabled());
		
	}
}
