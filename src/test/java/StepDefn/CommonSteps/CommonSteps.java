package StepDefn.CommonSteps;

import ConfigManager.ConfigurationManager;
import Pages.LoginPage.LoginPage;
import Utils.Utils;
import io.cucumber.java.en.Given;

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
}