package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage{
	
	public LoginPage(WebDriver driver){
		super(driver);
	}
	
	By email_txt=By.xpath("//input[@name=\"email\"]");
	By password_txtt=By.xpath("//input[@name=\"password\"]");
	By login_btnn=By.xpath("//input[@value=\"Login\"]");
	
	
	public void enterEmail(String email) {
		//driver.findElement(email_txt).clear();
        driver.findElement(email_txt).sendKeys(email);
    }

    public void enterPassword(String password) {
    	//driver.findElement(password_txtt).clear();
        driver.findElement(password_txtt).sendKeys(password);
    }

    public void SubmitLogin() {
        driver.findElement(login_btnn).click();
    }

}
