package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AccountRegistrationPage extends BasePage{
	
	public AccountRegistrationPage(WebDriver driver){
		super(driver);
	}
	
	By fitstname_txt=By.xpath("//input[@name=\"firstname\"]");
	By lastname_txt=By.xpath("//input[@name=\"lastname\"]");
	By email_txt=By.xpath("//input[@name=\"email\"]");
	By telephone_txt=By.xpath("//input[@name=\"telephone\"]");
	By passwor_txt=By.xpath("//input[@name=\"password\"]");
	By conPassword_txt=By.xpath("//input[@name=\"confirm\"]");
	By chechbox_btn=By.name("agree");
	By submit_btn=By.xpath("//input[@value=\"Continue\"]");
	By registrationmessage=By.xpath("//h1[text()=\"Your Account Has Been Created!\"]");

	
	
	public void FirstName(String firstname) {
		driver.findElement(fitstname_txt).sendKeys(firstname);
	}
	
	public void lastName(String lastname) {
		driver.findElement(lastname_txt).sendKeys(lastname);
	}
	
	public void Email(String email) {
		driver.findElement(email_txt).sendKeys(email);
	}
	
	public void Telephone(String telephone) {
		driver.findElement(telephone_txt).sendKeys(telephone);
	}
	
	public void Password(String pwd) {
		driver.findElement(passwor_txt).sendKeys(pwd);
	}
	
	public void ConfirmPassword(String confirmpwd) {
		driver.findElement(conPassword_txt).sendKeys(confirmpwd);
	}
	
	public void CheckBox() {
		driver.findElement(chechbox_btn).click();
	}
	
	public void Submit() {
		driver.findElement(submit_btn).click();
	}
	
	public String Accountcreated() {
		try {
			return driver.findElement(registrationmessage).getText();	
			}catch(Exception e) {
				return (e.getMessage());
			}}
}