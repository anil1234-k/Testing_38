package Com_TestCases;

import org.testng.annotations.Test;

import Com_Page_Objects.LoginPage;
import Com_Reusable_class.BaseClass;

public class TC_01_LoginFunctionality extends BaseClass{

	public LoginPage lp;
	@Test
	public void LoginTest() {
		lp = new LoginPage(driver);
		lp.setusername();
		lp.setpassword();
		lp.clickloginButton();
	}
}
