package org.wipro.automation.sd.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.wipro.automation.sd.utilitiesPkg.ReadDataProp;

public class SignupPage_PF 
{

	WebDriver driver;  //global variable
	
	public SignupPage_PF(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(name="birthday_day")
	WebElement dob_day_element;
	
	public void click_createnewaccount_button() throws Exception
	{
		driver.findElement(By.xpath(ReadDataProp.read_element_data("login_createnewaccount_xpath"))).click();
	}
	
	public void enter_firstname_textbox(String fname) throws Exception
	{
		driver.findElement(By.name(ReadDataProp.read_element_data("signup_firstname_name"))).sendKeys(fname);
	}
	
	public void enter_lastname_textbox(String lname) throws Exception
	{
		driver.findElement(By.name(ReadDataProp.read_element_data("signup_lastname_name"))).sendKeys(lname);
	}
	
	public void select_dob_day(String day) throws Exception
	{
		
		//WebElement dob_day_element = driver.findElement(By.name(ReadDataProp.read_element_data("signup_birthday_day_name")));
		
		Select dob_day = new Select(dob_day_element);
		dob_day.selectByVisibleText(day);
		
	}
	
	public void select_dob_month(String month) throws Exception
	{
		
		Select dob_month = new Select(driver.findElement(By.name(ReadDataProp.read_element_data("signup_birthday_month_name"))));
		dob_month.selectByVisibleText(month);
		
	}
	
	public void select_dob_year(String year) throws Exception
	{
		
		Select dob_year = new Select(driver.findElement(By.name(ReadDataProp.read_element_data("signup_birthday_year_name"))));
		dob_year.selectByVisibleText(year);
		
	}
	
	
	public void click_gender_male() throws Exception
	{
		driver.findElement(By.xpath(ReadDataProp.read_element_data("signup_gender_male_xpath"))).click();
	}

	public void enter_username_textbox(String uname) throws Exception
	{
		driver.findElement(By.name(ReadDataProp.read_element_data("signup_username_name"))).sendKeys(uname);
	}
	
	
	public void enter_password_textbox(String pass) throws Exception
	{
		driver.findElement(By.name(ReadDataProp.read_element_data("signup_password_name"))).sendKeys(pass);
	}
	
	public void click_signup_button() throws Exception
	{
		driver.findElement(By.name(ReadDataProp.read_element_data("signup_signupbttn_name"))).click();
	}
	
	
}
