package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    By email_txt = By.xpath("//input[@name='email']");
    By password_txt = By.xpath("//input[@name='password']");
    By login_btn = By.xpath("//input[@value='Login']");
    By warningMsg = By.xpath("//div[contains(@class,'alert-danger')]");

    public void enterEmail(String email) {
        driver.findElement(email_txt).sendKeys(email);
    }

    public void enterPassword(String password) {
        driver.findElement(password_txt).sendKeys(password);
    }

    public void SubmitLogin() {
        driver.findElement(login_btn).click();
    }

    // FIXED - safe check
    public boolean isLoginErrorDisplayed() {
        try {
            return driver.findElement(warningMsg).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
