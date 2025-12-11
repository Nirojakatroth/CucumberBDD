package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddNewUser {
    public WebDriver driver;
     WebDriverWait wait;

    public AddNewUser(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By Admin_btn= By.xpath("//span[normalize-space()='Admin']");
    By Add_btn=By.xpath("//button[normalize-space()=\"Add\"]");

    //dropdowns
    By userRoleDropdown = By.xpath("//label[text()='User Role']/following::div[contains(@class,'oxd-select-text')][1]");
    By statusDropdown    = By.xpath("//label[text()='Status']/following::div[contains(@class,'oxd-select-text')][1]");

    //options
    By userRole_Admin    = By.xpath("//div[@role='option']//span[text()='Admin']");
    By userRole_ESS      = By.xpath("//div[@role='option']//span[text()='ESS']");
    By status_Enabled    = By.xpath("//div[@role='option']//span[text()='Enabled']");
    By status_Disabled   = By.xpath("//div[@role='option']//span[text()='Disabled']");


    // Fields
    By employeeName = By.xpath("//input[@placeholder='Type for hints...']");
  //  By employeeAutoSuggestion = By.xpath("//div[@role='option']//span[contains(text(), '" + name + "')]");
    By usernameField = By.xpath("//label[text()='Username']/following::input[1]");
    By passwordField = By.xpath("//label[text()='Password']/following::input[1]");
    By confirmPasswordField = By.xpath("//label[text()='Confirm Password']/following::input[1]");
    By saveButton = By.xpath("//button[normalize-space()='Save']");


    // Click Admin
    public void clickAdminMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(Admin_btn)).click();

    }

    // Click Add button
    public void clickAdd() {
        wait.until(ExpectedConditions.elementToBeClickable(Add_btn)).click();

    }

    public void selectUserRole(String option) {
        wait.until(ExpectedConditions.elementToBeClickable(userRoleDropdown)).click();

        if(option.equalsIgnoreCase("Admin")) {
            wait.until(ExpectedConditions.elementToBeClickable(userRole_Admin)).click();
        } else if(option.equalsIgnoreCase("ESS")) {
            wait.until(ExpectedConditions.elementToBeClickable(userRole_ESS)).click();
        }
    }

    public void selectStatus(String option) {
        wait.until(ExpectedConditions.elementToBeClickable(statusDropdown)).click();

        if(option.equalsIgnoreCase("Enabled")) {
            wait.until(ExpectedConditions.elementToBeClickable(status_Enabled)).click();
        } else if(option.equalsIgnoreCase("Disabled")) {
            wait.until(ExpectedConditions.elementToBeClickable(status_Disabled)).click();
        }
    }


    public void enterEmployeeName(String name) {
        WebElement empField = wait.until(ExpectedConditions.elementToBeClickable(employeeName));
        empField.click();
        empField.sendKeys(name);
        //wait.until(ExpectedConditions.visibilityOfElementLocated(employeeName)).sendKeys(name);
        By employeeAutoSuggestion = By.xpath("//div[@role='option']//span[contains(text(), '" + name + "')]");
        WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(employeeAutoSuggestion));
        option.click();

    }
    public void enterUsername(String uname) {
        driver.findElement(usernameField).sendKeys(uname);

    }

    public void enterPassword(String pwd) {
        driver.findElement(passwordField).sendKeys(pwd);
    }

    public void enterConfirmPassword(String cpwd) {
        driver.findElement(confirmPasswordField).sendKeys(cpwd);
    }

    public void clickSave() {
        driver.findElement(saveButton).click();
    }
}