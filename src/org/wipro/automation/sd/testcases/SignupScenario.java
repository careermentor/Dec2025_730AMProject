package org.wipro.automation.sd.testcases;

import org.testng.annotations.Test;
import org.wipro.automation.sd.basePkg.InitiateBrowser;
import org.wipro.automation.sd.pages.SignupPage;

public class SignupScenario extends InitiateBrowser
{

	@Test
	public void tc02_validate_signup_functionality_valid_credential() throws Exception
	{
		
		SignupPage signup = new SignupPage(driver);
		
		signup.click_createnewaccount_button();
		signup.enter_firstname_textbox("John");
		signup.enter_lastname_textbox("Leo");
		signup.select_dob_day("14");
		signup.select_dob_month("Jan");
		signup.select_dob_year("2014");
		
		signup.click_gender_male();
		
		signup.enter_username_textbox("user4@gmail.com");
		signup.enter_password_textbox("vcjvacjavjac");
		//signup.click_signup_button();
		
	}
	
}
