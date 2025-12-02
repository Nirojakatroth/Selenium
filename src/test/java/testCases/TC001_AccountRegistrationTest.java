package testCases;

import org.testng.annotations.Test;
import static org.testng.Assert.assertTrue;
import static org.testng.Assert.fail;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{
	
	@Test(groups= {"Regression", "Master"})
	void verify_regstration() {
		
		logger.info("*** Starting TC001_AccountRegistrationTest***");
		
		HomePage hp=new HomePage(driver);
		
		//try {
		hp.ClickMyAccount();
		logger.info("***Clicked My Account***");
		
		hp.ClickRegisterbtn();
		logger.info("Click register**");
		
		AccountRegistrationPage accreg=new AccountRegistrationPage(driver);
		
		logger.info("***Providing customer details***");
		accreg.FirstName(randomeString().toUpperCase());
		accreg.lastName(randomeString().toUpperCase());
		accreg.Email(randomeString()+"@gmail.com");
		accreg.Telephone(randomeNumber());
		
		String Password=randomeAlphaNumeric();	//if we write randomeAlphaNumericin pass and conpwd it will generate random different pwd
		
		accreg.Password(Password);
		accreg.ConfirmPassword(Password);
		accreg.CheckBox();
		accreg.Submit();
		
		logger.info("***Validate the message***");
		String message=accreg.Accountcreated();
		
		//if(message.equals("Your Account Has Been Created!!")) //if we dont want correct msg
		if(message.equals("Your Account Has Been Created!")) {	
			Assert.assertTrue(true);}
		else {
			logger.error("Failed");
			logger.debug("debug logs");
			Assert.assertTrue(false);
		}
		
		/*}catch(Exception e) {
			Assert.fail();
		}*/
		
		logger.info("*** Finished TC001_AccountRegistrationTest***");
		}
}
