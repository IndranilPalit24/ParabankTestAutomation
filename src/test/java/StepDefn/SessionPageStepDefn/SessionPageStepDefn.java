package StepDefn.SessionPageStepDefn;

import ConfigManager.ConfigurationManager;
import Pages.AccountsOverviewPage.AccountsOverviewPage;
import Utils.Utils;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class SessionPageStepDefn {
    private final AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage();

    //==================== NEGATIVE SCENARIO: open an account page after logging out ====================

    @When("User opens the Accounts Overview page address directly")
    public void userOpensTheAccountsOverviewPageAddressDirectly(){
        //Logout must finish first, otherwise the direct navigation races the logout redirect
        accountsOverviewPage.waitForLogoutPage();
        Utils.navigateTo(ConfigurationManager.getURL().replace("index.htm", "overview.htm"));
    }

    @Then("the account table should not be shown")
    public void theAccountTableShouldNotBeShown(){
        Assert.assertFalse(accountsOverviewPage.isAccountTableVisible(),
            "Account data was shown after logout");
    }
}
