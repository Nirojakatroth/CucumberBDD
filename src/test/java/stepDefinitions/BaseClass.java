package stepDefinitions;

import PageObjects.AddNewUser;
import PageObjects.LoginPage;
import PageObjects.SearchUser;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import utilities.WaitHelper;

import java.util.Properties;

public class BaseClass {

    public WebDriver driver;
    private static final Logger log = LogManager.getLogger(LoginPage.class);
    WaitHelper waitHelper;
    public AddNewUser newUser;
    public LoginPage lp;
    public SearchUser su;
    public Properties configprop;

}
