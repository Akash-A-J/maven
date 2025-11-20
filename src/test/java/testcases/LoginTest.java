package testcases;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.Base;
import pages.LoginPage;

public class LoginTest extends Base{
	LoginPage obj;
	@BeforeClass
	public void login() {
		obj=new LoginPage(driver);
	}
	@Test
	public void tc001() {
		obj.setUname("Akash A J");
		obj.setPassw("akash123");
		obj.setClick();
	}
}
