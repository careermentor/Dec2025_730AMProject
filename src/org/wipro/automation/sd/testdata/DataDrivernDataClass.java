package org.wipro.automation.sd.testdata;

import org.testng.annotations.DataProvider;

public class DataDrivernDataClass 
{

	@DataProvider(name="login")
	public Object[][] login_data()
	{
		//String data1 = "user1";
	//	Object[] data2 = {"user1","pass1"};  //1-D array
		
		Object[][] data3 = {{"standard_user","secret_sauce"},{"problem_user","vbavbkvb"},{"error_user","vbavbakvb"}};  //2-D array
		
		return data3;
		
	}
	
	
	@DataProvider(name="signup")
	public Object[][] signup_data()
	{
		//String data1 = "user1";
	//	Object[] data2 = {"user1","pass1"};  //1-D array
		
		Object[][] data3 = {{"John","Lee","15","Jan","2010"},{"Max","Seo","16","Feb","2011"},{"David","Manual","17","Mar","2012"}};  //2-D array
		
		return data3;
		
	}
	
}
