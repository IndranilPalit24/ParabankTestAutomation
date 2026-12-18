package StepDefn.LoginPageStepDefn;

import ConfigManager.ConfigurationManager;
import Pages.AccountsOverviewPage.AccountsOverviewPage;
import Pages.LoginPage.LoginPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginPageStepDefn {
    private final LoginPage loginPage = new LoginPage();
    private final AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage();
    private static final String INVALID_LOGIN_ERROR = "The username and password could not be verified.";
    private static final String EMPTY_LOGIN_ERROR = "Please enter a username and password.";
    private static final String ERROR_HEADING = "Error!";
    private static final String CUSTOMER_LOGIN_PANEL_EXPECTATION = "Expected Customer Login panel to be shown after logout";
    private static final String ACCOUNT_SERVICES_MENU_EXPECTATION = "Expected Account Services menu to be hidden after logout";
    private static final String WELCOME_TEXT_EXPECTATION = "Expected Welcome text to be hidden after logout";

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

    //==================== POSITIVE SCENARIO: logout ====================

    @When("User clicks \"Log Out\" in Account Services")
    public void userClicksLogOutInAccountServices(){
        accountsOverviewPage.clickLogOut();
    }

    @Then("the Customer Login panel should be shown")
    public void theCustomerLoginPanelShouldBeShown(){
        loginPage.waitForCustomerLoginPage();
        Assert.assertTrue(loginPage.isCustomerLoginPanelShown(),
            CUSTOMER_LOGIN_PANEL_EXPECTATION);
    }

    @Then("the Account Services menu should not be shown")
    public void theAccountServicesMenuShouldNotBeShown(){
        accountsOverviewPage.waitForLogoutPage();
        accountsOverviewPage.waitForAccountServicesMenuGone();
        Assert.assertFalse(accountsOverviewPage.isAccountServicesMenuVisible(),
            ACCOUNT_SERVICES_MENU_EXPECTATION);
    }

    @Then("Welcome text should not be shown")
    public void welcomeTextShouldNotBeShown(){
        accountsOverviewPage.waitForLogoutPage();
        accountsOverviewPage.waitForWelcomeTextGone();
        Assert.assertFalse(accountsOverviewPage.isWelcomeTextVisible(),
            WELCOME_TEXT_EXPECTATION);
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

    //==================== NEGATIVE SCENARIO: empty login ====================

    @When("User leaves username and password empty")
    public void userLeavesUsernameAndPasswordEmpty(){
        loginPage.enterUsername("");
        loginPage.enterPassword("");
    }

    @Then("User should see the \"Error!\" heading")
    public void userShouldSeeTheErrorHeading(){
        Assert.assertEquals(loginPage.getErrorHeading(), ERROR_HEADING,
            "Error heading for empty login did not match");
    }

    @Then("User should see the empty login error message")
    public void userShouldSeeTheEmptyLoginErrorMessage(){
        Assert.assertEquals(loginPage.getErrorMessage(), EMPTY_LOGIN_ERROR,
            "Error message for empty login did not match");
    }
}
