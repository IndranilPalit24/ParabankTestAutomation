package StepDefn.CommonSteps;

import ConfigManager.ConfigurationManager;
import Pages.AccountsOverviewPage.AccountsOverviewPage;
import Pages.LoginPage.LoginPage;
import Utils.Utils;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class CommonSteps{
    @Given("User opens the Para Bank application")
    public void userOpensTheParaBankApplication(){
        Utils.navigateTo(ConfigurationManager.getURL());
    }

    @Given("User is logged in to Para Bank")
    public void userIsLoggedInToParaBank(){
        new LoginPage().loginAs(ConfigurationManager.getProperty("username"),
            ConfigurationManager.getProperty("password"));
    }

    @When("User opens Accounts Overview from left menu")
    public void userOpensAccountsOverviewFromLeftMenu(){
        AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage();
        accountsOverviewPage.clickAccountsOverviewLink();
        accountsOverviewPage.waitForAccountsOverviewPage();
    }
}