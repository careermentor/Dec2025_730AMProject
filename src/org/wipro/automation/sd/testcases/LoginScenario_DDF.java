package org.wipro.automation.sd.testcases;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.wipro.automation.sd.basePkg.InitiateBrowser;
import org.wipro.automation.sd.pages.LoginPage;
import org.wipro.automation.sd.testdata.DataDrivernDataClass;

public class LoginScenario_DDF extends InitiateBrowser
{

	@Test(dataProvider="login",dataProviderClass=DataDrivernDataClass.class)
	public void tc01_validate_login_functionality_valid_credential(String username, String password) throws Exception
	{
		
		LoginPage login = new LoginPage(driver);
		
		login.enter_username_textbox(username);
		login.enter_password_textbox(password);
		login.click_login_button();
		
		//because "this.driver" is null
		
	}
	
	
	
	
}
