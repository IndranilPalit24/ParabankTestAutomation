package StepDefn.NavigationPageStepDefn;

import Pages.AccountsOverviewPage.AccountsOverviewPage;
import Pages.LoginPage.LoginPage;
import Pages.NavigationPage.NavigationPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class NavigationPageStepDefn {
    private final AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage();
    private final NavigationPage navigationPage = new NavigationPage();
    private final LoginPage loginPage = new LoginPage();

    //==================== POSITIVE SCENARIO: Account Services navigation ====================

    @When("Click {string} in Account Services")
    public void clickLinkInAccountServices(String link){
        accountsOverviewPage.clickAccountServicesLink(link);
    }

    @Then("the page shows heading {string}")
    public void thePageShowsHeading(String expectedHeading){
        navigationPage.waitForPageHeading(expectedHeading);
        String actualHeading = navigationPage.getPageHeading(expectedHeading);
        Assert.assertEquals(actualHeading, expectedHeading,
            "Expected page heading '"+expectedHeading+"' but was: "+actualHeading);
    }

    @Then("no error message is shown")
    public void noErrorMessageIsShown(){
        Assert.assertFalse(loginPage.isErrorMessageVisible(),
            "Expected no ParaBank error message to be shown");
    }
}
