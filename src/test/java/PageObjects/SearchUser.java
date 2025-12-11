package PageObjects;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.WaitHelper;

import java.time.Duration;

public class SearchUser {

    public WebDriver driver;
    //WebDriverWait wait;
    WaitHelper waitHelper;
    AddNewUser add;

    public SearchUser(WebDriver driver) {
        this.driver = driver;
        waitHelper=new WaitHelper(driver);
       // wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    By Admin_btn = By.xpath("//span[normalize-space()='Admin']");
    By UserName_txtt = By.xpath("//label[text()=\"Username\"]//following::input[@class=\"oxd-input oxd-input--active\"]");
    By userRoleDropdown = By.xpath("//label[text()='User Role']/following::div[contains(@class,'oxd-select-text')][1]");
    By statusDropdown = By.xpath("//label[text()='Status']/following::div[contains(@class,'oxd-select-text')][1]");

    //options
    By userRole_Admin = By.xpath("//div[@role='option']//span[text()='Admin']");
    By userRole_ESS = By.xpath("//div[@role='option']//span[text()='ESS']");
    By status_Enabled = By.xpath("//div[@role='option']//span[text()='Enabled']");
    By status_Disabled = By.xpath("//div[@role='option']//span[text()='Disabled']");

    By Emp_name = By.xpath("//label[text()=\"Employee Name\"]//following::input[@placeholder=\"Type for hints...\"]");
    By Search_btn = By.xpath("//button[@type=\"submit\"]");
    By recordFound = By.xpath("//span[contains(normalize-space(), 'Record Found')]");
    By noRecordFound = By.xpath("//span[contains(normalize-space(), \"No Records Found\")]");
    By tableRows = By.xpath("//div[@class='oxd-table-body']/div");

    public void ClickAdmin() {
        driver.findElement(Admin_btn).click();
    }

    public void EnterUserName(String Username) {
        waitHelper.WaitForElement(UserName_txtt, 10);
       // wait.until(ExpectedConditions.visibilityOfElementLocated(UserName_txtt)).sendKeys(Username);
        driver.findElement(UserName_txtt).sendKeys(Username);
    }

    public void selectUserRole(String option) {
        waitHelper.waitAndClick(userRoleDropdown, 10);
        //wait.until(ExpectedConditions.elementToBeClickable(userRoleDropdown)).click();

        if (option.equalsIgnoreCase("Admin")) {
            waitHelper.waitAndClick(userRole_Admin, 10);
           // wait.until(ExpectedConditions.elementToBeClickable(userRole_Admin)).click();
        } else if (option.equalsIgnoreCase("ESS")) {
            waitHelper.waitAndClick(userRole_ESS, 10);
           // wait.until(ExpectedConditions.elementToBeClickable(userRole_ESS)).click();
        }
    }

    public void selectStatus(String option) {
        waitHelper.waitAndClick(statusDropdown,10);
        //wait.until(ExpectedConditions.elementToBeClickable(statusDropdown)).click();

        if (option.equalsIgnoreCase("Enabled")) {
            waitHelper.waitAndClick(status_Enabled, 10);
           // wait.until(ExpectedConditions.elementToBeClickable(status_Enabled)).click();
        } else if (option.equalsIgnoreCase("Disabled")) {
            waitHelper.waitAndClick(status_Disabled,10);
            //wait.until(ExpectedConditions.elementToBeClickable(status_Disabled)).click();
        }
    }

    public void enterEmployeeName(String name) {
        waitHelper.WaitForElement(Emp_name, 10);  // wait
        WebElement empField = driver.findElement(Emp_name);
        empField.click();
        empField.sendKeys(name);
        //wait.until(ExpectedConditions.visibilityOfElementLocated(employeeName)).sendKeys(name);
        By employeeAutoSuggestion = By.xpath("//div[@role='option']//span[contains(text(), '" + name + "')]");
        // WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(employeeAutoSuggestion));
        waitHelper.WaitForElement(employeeAutoSuggestion, 10);  // << Using WaitHelper
        driver.findElement(employeeAutoSuggestion).click();
    }

    public void Search() {
        driver.findElement(Search_btn).click();
    }

    public void validateRecordOrNot() throws InterruptedException {
        Thread.sleep(3000);
        boolean noRecord = driver.findElements(noRecordFound).size() > 0;
        boolean hasRows = driver.findElements(tableRows).size() > 0;

        if (hasRows && !noRecord) {
            System.out.println("RECORD FOUND");
        } else if (noRecord) {
            System.out.println("NO RECORDS FOUND");
        } else {
            Assert.fail("Unable to determine search result!");
        }
    }

}