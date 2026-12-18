package StepDefn.ContactUsPageStepDefn;

import Pages.ContactUsPage.ContactUsPage;
import Pages.NavigationPage.NavigationPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.List;

public class ContactUsPageStepDefn {
    private static final List<String> REQUIRED_FIELD_MESSAGES = List.of(
        "Name is required.",
        "Email is required.",
        "Phone is required.",
        "Message is required.");

    private final NavigationPage navigationPage = new NavigationPage();
    private final ContactUsPage contactUsPage = new ContactUsPage();

    //==================== NEGATIVE SCENARIO: customer care form with all fields empty ====================

    @When("User clicks \"contact\" in the header")
    public void userClicksContactInTheHeader(){
        navigationPage.clickContactLink();
        contactUsPage.waitForContactUsPage();
    }

    @When("User clicks the Send to Customer Care button")
    public void userClicksTheSendToCustomerCareButton(){
        contactUsPage.clickSendToCustomerCare();
    }

    @Then("User should see the required message for each customer care field")
    public void userShouldSeeTheRequiredMessageForEachCustomerCareField(){
        Assert.assertEquals(contactUsPage.getFieldErrorMessages(), REQUIRED_FIELD_MESSAGES,
            "Required field messages on Customer Care did not match");
    }
}
