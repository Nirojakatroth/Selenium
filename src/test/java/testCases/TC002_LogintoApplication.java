package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountPageAfterLogin;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBase.BaseClass;

public class TC002_LogintoApplication extends BaseClass {
	
	
	@Test(groups= {"Sanity", "Master"})
	public void verifyLogin() {
		
		logger.info("***Starting TC002_LogintoApplication ***");
		
		try {
		HomePage hm=new HomePage(driver);
		hm.ClickMyAccount();
		hm.ClickLogin();
		
		logger.info("Entered email and password");
		LoginPage login=new LoginPage(driver);
		login.enterEmail(p.getProperty("email"));
		login.enterPassword(p.getProperty("password"));
		login.SubmitLogin();
		logger.info("User is succesfully logged");
		
		
		AccountPageAfterLogin ap=new AccountPageAfterLogin(driver);
		boolean targerpage=ap.MyAccountHeading();
		Assert.assertEquals(targerpage, true, "login failed");
		//Assert.assertTrue(targerpage);
		
		}catch(Exception e) {
			Assert.fail();
		}
		
		logger.info("***Finished TC002_LogintoApplication ***");
	}

}
