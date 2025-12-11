package stepDefinitions;

import PageObjects.AddNewUser;
import PageObjects.LoginPage;
import PageObjects.SearchUser;
import io.cucumber.java.en.Given;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps extends BaseClass {


    private static final Logger log = LogManager.getLogger(LoginPage.class);

    @Given("I launch chrome browser")
    public void i_launch_chrome_browser() {
        driver=new ChromeDriver();
        lp=new LoginPage(driver);
        su=new SearchUser(driver);
    }

    @When("I open OrangeHRM url {string}")
    public void i_open_orange_hrm_url(String url) {
        driver.get(url);
        driver.manage().window().maximize();
    }
    @When("User enters Username as {string} and Password as {string}")
    public void user_enters_user_as_and_password_as(String Username, String Password) {
        log.info("User is entering username and password");
        lp.EnterUserName(Username);
        lp.enterPassword(Password);
    }

    @When("Click on Login button")
    public void click_on_login_button() {
        log.info("User logged succesfull");
        lp.SubmitLogin();
    }

    @Then("Validate login result {string}")
    public void validate_login_result(String expected) {
        log.info("User validating the message");

        if(expected.equals("success")) {
            Assert.assertTrue(driver.getTitle().contains("OrangeHRM"));
        }
        else if(expected.equals("failure")) {
            Assert.assertTrue(driver.getPageSource().contains("Invalid credentials"));
        }
    }

    @When("User clicks on logout button")
    public void user_clicks_on_logout_button() throws InterruptedException {
        log.info("User logged out succesfully");

        // Only logout when user is actually logged in
        if(driver.getPageSource().contains("Invalid credentials")) {
            System.out.println("No logout shown for invalid login, skipping step.");
            return;
        }

        lp.ClickLogout();
        Thread.sleep(3000);
    }

    @Then("Close browser")
    public void close_browser() {
        log.info("User close the browser");
        driver.quit();
    }

    //Add New User page

    @When("Click Admin menu")
    public void click_admin_menu() {
        newUser=new AddNewUser(driver);
        newUser.clickAdminMenu();
        su = new SearchUser(driver);

    }

    @When("Click Add button")
    public void click_add_button() {
        newUser.clickAdd();
    }

    @When("Select User Role as {string}")
    public void select_user_role_as(String option) {
        newUser.selectUserRole(option);
    }

    @When("Select Status as {string}")
    public void select_status_as(String option) {
        newUser.selectStatus(option);
    }

    @When("Enter Employee Name {string}")
    public void enter_employee_name(String name) {
        newUser.enterEmployeeName(name);
    }

    @When("Enter New Username {string}")
    public void enter_new_username(String uname) {
        newUser.enterUsername(uname);
    }

    @When("Enter New Password {string}")
    public void enter_new_password(String pwd) {
        newUser.enterPassword(pwd);
    }

    @When("Enter Confirm Password {string}")
    public void enter_confirm_password(String cpwd) {
        newUser.enterConfirmPassword(cpwd);
    }

    @Then("Click Save button")
    public void click_save_button() {
        newUser.clickSave();
    }

    //Search User

    @When("Enter the userName as {string}")
    public void enter_the_username_as(String username) {
        // prevent NULL POINTER
        if (su == null) {
            su = new SearchUser(driver);
        }

        su.EnterUserName(username);
    }

    @When("Select the User Role as {string}")
    public void select_the_user_role_as(String role) {
        su.selectUserRole(role);
    }

    @When("Enter the Employee Name {string}")
    public void enter_the_employee_name(String empName) {
        su.enterEmployeeName(empName);
    }

    @When("Select the Status as {string}")
    public void select_the_status_as(String status) {
        su.selectStatus(status);
    }

    @Then("Click Search")
    public void click_search() {
        su.Search();
    }

    @Then("Validate Record or No Record")
    public void validate_record_or_no_record() throws InterruptedException {
        su.validateRecordOrNot();

    }

}
