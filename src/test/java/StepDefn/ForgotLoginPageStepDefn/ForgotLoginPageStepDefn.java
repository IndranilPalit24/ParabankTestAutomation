package StepDefn.ForgotLoginPageStepDefn;

import Pages.ForgotLoginPage.ForgotLoginPage;
import Pages.LoginPage.LoginPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.List;

public class ForgotLoginPageStepDefn {
    private static final List<String> REQUIRED_FIELD_MESSAGES = List.of(
        "First name is required.",
        "Last name is required.",
        "Address is required.",
        "City is required.",
        "State is required.",
        "Zip Code is required.",
        "Social Security Number is required.");

    private final LoginPage loginPage = new LoginPage();
    private final ForgotLoginPage forgotLoginPage = new ForgotLoginPage();

    //==================== NEGATIVE SCENARIO: customer lookup with all fields empty ====================

    @When("User clicks \"Forgot login info?\" in Customer Login")
    public void userClicksForgotLoginInfoInCustomerLogin(){
        loginPage.clickForgotLoginInfoLink();
        forgotLoginPage.waitForForgotLoginPage();
    }

    @When("User clicks the Find My Login Info button")
    public void userClicksTheFindMyLoginInfoButton(){
        forgotLoginPage.clickFindMyLoginInfo();
    }

    @Then("User should see the required message for each customer lookup field")
    public void userShouldSeeTheRequiredMessageForEachCustomerLookupField(){
        Assert.assertEquals(forgotLoginPage.getFieldErrorMessages(), REQUIRED_FIELD_MESSAGES,
            "Required field messages on Customer Lookup did not match");
    }
}
