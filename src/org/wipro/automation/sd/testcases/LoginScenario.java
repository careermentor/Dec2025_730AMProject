package org.wipro.automation.sd.testcases;

import org.testng.annotations.Test;
import org.wipro.automation.sd.basePkg.InitiateBrowser;
import org.wipro.automation.sd.pages.LoginPage;
import org.wipro.automation.sd.pages.LoginPage_PF;

public class LoginScenario extends InitiateBrowser
{

	@Test
	public void tc01_validate_login_functionality_valid_credential() throws Exception
	{
		
		LoginPage_PF login = new LoginPage_PF(driver);
		
		login.enter_username_textbox("standard_user");
		login.enter_password_textbox("secret_sauce");
		login.click_login_button();
		
		//because "this.driver" is null
		
	}
	
}
