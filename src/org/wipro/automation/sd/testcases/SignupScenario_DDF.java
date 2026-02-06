package org.wipro.automation.sd.testcases;

import org.testng.annotations.Test;
import org.wipro.automation.sd.basePkg.InitiateBrowser;
import org.wipro.automation.sd.pages.SignupPage;
import org.wipro.automation.sd.testdata.DataDrivernDataClass;

public class SignupScenario_DDF extends InitiateBrowser
{

	@Test(dataProvider="signup",dataProviderClass=DataDrivernDataClass.class)
	public void tc02_validate_signup_functionality_valid_credential(String firstname, String lastname, String day, String month, String year) throws Exception
	{
		
		SignupPage signup = new SignupPage(driver);
		
		signup.click_createnewaccount_button();
		signup.enter_firstname_textbox(firstname);
		signup.enter_lastname_textbox(lastname);
		signup.select_dob_day(day);
		signup.select_dob_month(month);
		signup.select_dob_year(year);
		
		signup.click_gender_male();
		
		signup.enter_username_textbox("user4@gmail.com");
		signup.enter_password_textbox("vcjvacjavjac");
		//signup.click_signup_button();
		
	}
	
}
