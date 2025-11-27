//package pageObjects;
//
//import java.time.Duration;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//public class AccountPageAfterLogin extends BasePage {
//
//    public AccountPageAfterLogin(WebDriver driver) {
//        super(driver);
//    }
//
//    By messageHeading = By.xpath("//h2[text()='My Account']");
//    By invalidmsg = By.xpath("//div[contains(@class,'alert-danger')]");
//
//    // TOP MENU ITEMS
//    By myAccountMenu = By.xpath("//span[text()='My Account']");
//    By logout = By.xpath("//a[text()='Logout']");
//    By continuepage = By.xpath("//a[text()='Continue']");
//
//    public boolean MyAccountHeading() {
//        try {
//            return driver.findElement(messageHeading).isDisplayed();
//        } catch (Exception e) {
//            return false;
//        }
//    }
//
//    public boolean InvalidWarningmsg() {
//        try {
//            return driver.findElement(invalidmsg).isDisplayed();
//        } catch (Exception e) {
//            return false;
//        }
//    }
//
//    public void clickLogout() throws InterruptedException {
////        try {
////            // OPEN THE DROPDOWN
////            driver.findElement(myAccountMenu).click();
//            Thread.sleep(500);
//
//            // CLICK LOGOUT
//            driver.findElement(logout).click();
////        } catch (Exception e) {
////            System.out.println("Logout not clicked: " + e.getMessage());
////        }
//    }
//
//
//    public void ClickContinue() {
//        driver.findElement(continuepage).click();
//    }
//}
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
    By invalidmsg = By.xpath("//div[contains(@class,'alert-danger')]");

    // TOP MENU ITEMS
    By myAccountMenu = By.xpath("//span[text()='My Account']");
    By logout = By.xpath("//a[text()='Logout']");
    By continuepage = By.xpath("//a[text()='Continue']");

    // -------------------------------
    // CHECK MY ACCOUNT HEADING
    // -------------------------------
    public boolean MyAccountHeading() {
        try {
            return driver.findElement(messageHeading).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // -------------------------------
    // CHECK INVALID WARNING
    // -------------------------------
    public boolean InvalidWarningmsg() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(invalidmsg)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // -------------------------------
    // CLICK LOGOUT
    // -------------------------------
    public void clickLogout() {
        try {
//            // 1. Open My Account dropdown
//            driver.findElement(myAccountMenu).click();

            // 2. Click Logout
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
            wait.until(ExpectedConditions.elementToBeClickable(logout)).click();

        } catch (Exception e) {
            System.out.println("Logout failed: " + e.getMessage());
        }
    }

    // -------------------------------
    // CLICK CONTINUE BUTTON
    // -------------------------------
    public void ClickContinue() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
            wait.until(ExpectedConditions.elementToBeClickable(continuepage)).click();
        } catch (Exception e) {
            System.out.println("Continue not clicked: " + e.getMessage());
        }
    }
}
