package PageObjects;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import stepDefinitions.BaseClass;
import utilities.WaitHelper;

public class LoginPage {
    public WebDriver driver;
    //WebDriverWait wait;
    WaitHelper waitHelper;
    private static final Logger log = LogManager.getLogger(LoginPage.class);

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        waitHelper =new WaitHelper(driver);
        //wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By username_txt = By.xpath("//input[@placeholder='Username']");
    By password_txt = By.xpath("//input[@type='password']");
    By login_btn = By.xpath("//button[@type='submit']");
    By profile_menu = By.xpath("//span[@class='oxd-userdropdown-tab']");
    By logout_btn = By.xpath("//a[text()='Logout']");


    public void EnterUserName(String Username) {
        log.info("Entering Username: " + Username);
        waitHelper.WaitForElement(username_txt, 10);
        driver.findElement(username_txt).sendKeys(Username);
    }


    public void enterPassword(String Password) {
        log.info("Entering Password: " + Password);
        waitHelper.WaitForElement(password_txt, 10);
        driver.findElement(password_txt).clear();
        driver.findElement(password_txt).sendKeys(Password);
    }

    public void SubmitLogin() {
        log.info("Submit login");
        waitHelper.waitAndClick(login_btn, 10);
    }

    public void ClickLogout() {
        log.info("Click logout");
        waitHelper.waitAndClick(profile_menu, 10);
        waitHelper.waitAndClick(logout_btn, 10);
    }
}

/*package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.WaitHelper;

import java.time.Duration;

public class LoginPage {
    public WebDriver driver;
    WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        //WaitHelper wh=new WaitHelper(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    By username_txt = By.xpath("//input[@placeholder='Username']");
    By password_txt = By.xpath("//input[@type='password']");
    By login_btn = By.xpath("//button[@type='submit']");
    By profile_menu = By.xpath("//span[@class='oxd-userdropdown-tab']");
    By logout_btn = By.xpath("//a[text()='Logout']");

    public void enterUser(String Username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(username_txt));
        driver.findElement(username_txt).clear();
        driver.findElement(username_txt).sendKeys(Username);
    }

    public void enterPassword(String Password) {
       wait.until(ExpectedConditions.visibilityOfElementLocated(password_txt));
        driver.findElement(password_txt).clear();
        driver.findElement(password_txt).sendKeys(Password);
    }

    public void SubmitLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(login_btn));
        driver.findElement(login_btn).click();
    }

    public void ClickLogout() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(profile_menu)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(logout_btn)).click();
    }
}*/