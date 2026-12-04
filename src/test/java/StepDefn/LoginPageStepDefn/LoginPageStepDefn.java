package StepDefn.LoginPageStepDefn;

import ConfigManager.ConfigurationManager;
import Pages.LoginPage.LoginPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginPageStepDefn {
    private final LoginPage loginPage = new LoginPage();
    private static final String INVALID_LOGIN_ERROR = "The username and password could not be verified.";

    //==================== SHARED STEPS (used by positive and negative) ====================

    @When("User Clicks on Login Button")
    public void userClicksOnLoginButton(){
        loginPage.clickLogin();
    }

    //==================== POSITIVE SCENARIO: valid login ====================

    @When("User enters valid username and password")
    public void userEntersValidUsernameAndPassword(){
        loginPage.enterUsername(ConfigurationManager.getProperty("username"));
        loginPage.enterPassword(ConfigurationManager.getProperty("password"));
    }

    @Then("User should be Redirected to the Main Page of the Para Bank Application")
    public void userShouldBeRedirectedToTheMainPageOfTheParaBankApplication(){
        loginPage.waitForAccountsOverviewPage();
        Assert.assertTrue(loginPage.getPageTitle().contains("Accounts Overview"),
            "Expected Accounts Overview page after valid login but was: "+loginPage.getPageTitle());
    }

    //==================== NEGATIVE SCENARIO: invalid login ====================

    @When("User enters invalid username and password")
    public void userEntersInvalidUsernameAndPassword(){
        //Username with timestamp so it can never match a real account
        loginPage.enterUsername("invalidUser"+System.currentTimeMillis());
        loginPage.enterPassword("wrongPassword");
    }

    @Then("User should see an error message indicating invalid login credentials")
    public void userShouldSeeAnErrorMessageIndicatingInvalidLoginCredentials(){
        Assert.assertEquals(loginPage.getErrorMessage(), INVALID_LOGIN_ERROR,
            "Error message for invalid login did not match");
    }
}
