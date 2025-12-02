package testCases;

	import org.testng.Assert;
	import org.testng.annotations.Test;

	import pageObjects.AccountPageAfterLogin;
	import pageObjects.HomePage;
	import pageObjects.LoginPage;
	import testBase.BaseClass;
	import utilities.DataProviders;

	public class TC003_LoginDataDrivenTest extends BaseClass {

	    @Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class, groups=("DataDriven"))
	    public void verify_login(String email, String pwd, String result) {

	    	logger.info("Starting TC_003");

		    try { 
		 
	        HomePage hm = new HomePage(driver);
	        hm.ClickMyAccount();
	        hm.ClickLogin();

	        LoginPage lp = new LoginPage(driver);
	        lp.enterEmail(email);
	        lp.enterPassword(pwd);
	        lp.SubmitLogin();

	        AccountPageAfterLogin ap = new AccountPageAfterLogin(driver);

	        boolean loginSuccess = ap.MyAccountHeading();
	        boolean warningShown = lp.isLoginErrorDisplayed();

	        if (result.equalsIgnoreCase("Valid")) {

	            if (loginSuccess) {
	                hm.ClickMyAccount();
	                hm.ClickLogout();
	            } else {
	                Assert.fail("Valid user failed login: " + email);
	            }

	        } else if (result.equalsIgnoreCase("Invalid")) {

	            if (warningShown) {
	                Assert.assertTrue(true); // correct invalid login
	            } else {
	                Assert.fail("Invalid user logged in successfully: " + email);
	            }
	        }
	        
		    } catch (Exception e) {
		    	
		        Assert.fail("Exception: " + e.getMessage());
		    }

		    logger.info("Finished TC_003");
		}
}
