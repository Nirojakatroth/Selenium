package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AccountPageAfterLogin extends BasePage {

    public AccountPageAfterLogin(WebDriver driver) {
        super(driver);
    }

    By messageHeading = By.xpath("//h2[text()='My Account']");
    By MyAccount_btn=By.xpath("//li[@class=\"dropdown\"]//child::a[@title=\"My Account\"]");
    By logout = By.xpath("//ul[@class=\"dropdown-menu dropdown-menu-right\"]//child::a[text()=\"Logout\"]");
    By continuepage = By.xpath("//a[text()='Continue']");
    
    
    public boolean MyAccountHeading() {
        try {
            return driver.findElement(messageHeading).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
   
    
    public void ClickAccount() {
    	driver.findElement(MyAccount_btn).click();
    }
    
    public void clickLogout() {
    	driver.findElement(logout).click();
    }
    
   
    public void ClickContinue() {
       driver.findElement(continuepage).click();
}
}