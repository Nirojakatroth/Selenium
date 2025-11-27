package testCases;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountPageAfterLogin;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBase.BaseClass;
import utilities.DataProviders;


/*data valid-login success-tc pass
 * data valid-login fail-tcfail
 * data invalid-login success-tcfail
 * data invalid-login unsuccess-tc pass*/

public class TC003_LoginDataDrivenTest extends BaseClass
{
//	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class)//getting dataprovider is in another package/diff class
//	public void Verify_loginDDT(String email, String password, String result) {
//		
//		logger.info("Starting TC_003");
//
//	    try {
//
//	        HomePage hm = new HomePage(driver);
//	        hm.ClickMyAccount();
//	        hm.ClickLogin();
//
//	        LoginPage login = new LoginPage(driver);
//	        login.enterEmail(email);
//	        login.enterPassword(password);
//	        login.SubmitLogin();
//
//	        AccountPageAfterLogin ap = new AccountPageAfterLogin(driver);
//	        boolean targetpage = ap.MyAccountHeading();
//	        boolean warningPage = ap.InvalidWarningmsg();
//
//	        if (result.equalsIgnoreCase("Valid"))
//	        {
//	            if (targetpage==true)
//	            {
//	                ap.clickLogout();
//	                ap.ClickContinue();
//	                Assert.assertTrue(true);
//	            }
//	            else
//	            {
//	                Assert.assertTrue(false);
//	            }
//	        }
//	        else if(result.equalsIgnoreCase("Invalid")) {
//	        	
//	        if (targetpage==true)
//	            {
//	                ap.clickLogout();
//	                ap.ClickContinue();
//	               Assert.assertTrue(false);
//	            }
//	            else
//	            {
//	                // Correct case (invalid should show warning)
//	                Assert.assertTrue(true);
//	            }
//	        }
//	       
//	    } catch (Exception e) {
//	    	  //driver.navigate().to(p.getProperty("appURL"));// prevents hang
//	        Assert.fail("Exception: " + e.getMessage());
//	    }
// 
//	    logger.info("Finished TC_003");
//	}
	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class)
	public void Verify_loginDDT(String email, String password, String result) {
	    
	    logger.info("Starting TC_003");

	    try {

	        HomePage hm = new HomePage(driver);
	        hm.ClickMyAccount();
	        hm.ClickLogin();

	        LoginPage login = new LoginPage(driver);
	        login.enterEmail(email);
	        login.enterPassword(password);
	        login.SubmitLogin();

	        AccountPageAfterLogin ap = new AccountPageAfterLogin(driver);

	        boolean targetpage = false;
	        boolean warningPage = false;

	        // ------------------------------
	        // SAFE CHECK FOR SUCCESS / FAIL
	        // ------------------------------
	        try { 
	            targetpage = ap.MyAccountHeading(); 
	        } catch (Exception e) { 
	            targetpage = false; 
	        }

	        try { 
	            warningPage = ap.InvalidWarningmsg(); 
	        } catch (Exception e) { 
	            warningPage = false; 
	        }

	        // ----------------------------------
	        //         MAIN DDT LOGIC
	        // ----------------------------------
	        if (result.equalsIgnoreCase("Valid"))
	        {
	            if (targetpage == true)
	            {
	                ap.clickLogout();
	                ap.ClickContinue();
	                Assert.assertTrue(true, "Valid data → Login success → PASS");
	            }
	            else
	            {
	                Assert.fail("Valid data → Login failed → FAIL");
	            }
	        }
	        else if (result.equalsIgnoreCase("Invalid"))
	        {
	            // invalid → should not login
	            if (targetpage == false && warningPage == true)
	            {
	                Assert.assertTrue(true, "Invalid data → Warning shown → PASS");
	            }
	            else
	            {
	                // invalid but login succeeded → must logout and fail
	                if (targetpage == true) {
	                    ap.clickLogout();
	                    ap.ClickContinue();
	                }
	                Assert.fail("Invalid data → Login succeeded → FAIL");
	            }
	        }

	    } catch (Exception e) {
	        Assert.fail("Unexpected exception: " + e.getMessage());
	    }

	    logger.info("Finished TC_003");
	}

}