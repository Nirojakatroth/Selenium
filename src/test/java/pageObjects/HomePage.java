package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    By MyAcc_btn = By.xpath("//a[@title='My Account']");
    By register_btn=By.xpath("//ul[@class=\"dropdown-menu dropdown-menu-right\"]//descendant::a[text()=\"Register\"]");
    By login_btn = By.linkText("Login");
    By logout_btn = By.xpath("//a[text()='Logout']");

    public void ClickMyAccount() {
        driver.findElement(MyAcc_btn).click();
    }
    
    public void ClickRegisterbtn() {
		driver.findElement(register_btn).click();
	}

    public void ClickLogin() {
        driver.findElement(login_btn).click();
    }

    public void ClickLogout() {
        driver.findElement(logout_btn).click();
    }
}

