package StepDefn.UpdateContactInfoPageStepDefn;

import Pages.AccountsOverviewPage.AccountsOverviewPage;
import Pages.UpdateContactInfoPage.UpdateContactInfoPage;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.Locale;

public class UpdateContactInfoPageStepDefn {
    private final AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage();
    private final UpdateContactInfoPage updateContactInfoPage = new UpdateContactInfoPage();
    private boolean customerDetailsPreFilled;
    private boolean phoneNumberRemembered;
    private String originalPhoneNumber;
    private String reopenedPhoneNumber;
    private String phoneNumberAfterCleanup;
    private String profileUpdateConfirmation;

    //==================== POSITIVE SCENARIO: update and restore phone number ====================

    @When("User captures the pre-filled customer contact details")
    public void userCapturesThePreFilledCustomerContactDetails(){
        customerDetailsPreFilled = updateContactInfoPage.areCustomerDetailsPreFilled();
    }

    @When("User remembers the current Phone # number")
    public void userRemembersTheCurrentPhoneNumber(){
        originalPhoneNumber = updateContactInfoPage.getPhoneNumber();
        phoneNumberRemembered = true;
    }

    @When("User changes Phone # to {string}")
    public void userChangesPhoneNumber(String phoneNumber){
        updateContactInfoPage.enterPhoneNumber(phoneNumber);
    }

    @When("User clicks \"Update Profile\"")
    public void userClicksUpdateProfile(){
        updateContactInfoPage.clickUpdateProfile();
    }

    @When("User captures the profile update confirmation")
    public void userCapturesTheProfileUpdateConfirmation(Scenario scenario){
        profileUpdateConfirmation = updateContactInfoPage.getProfileUpdateConfirmation();
        scenario.log("Profile update confirmation: "+profileUpdateConfirmation);
    }

    @When("User captures the Phone # from the reopened profile")
    public void userCapturesThePhoneNumberFromTheReopenedProfile(){
        reopenedPhoneNumber = updateContactInfoPage.getPhoneNumber();
    }

    @When("User restores the remembered Phone # number")
    public void userRestoresTheRememberedPhoneNumber(){
        if(!phoneNumberRemembered){
            throw new IllegalStateException("The original phone number was not captured");
        }
        updateContactInfoPage.enterPhoneNumber(originalPhoneNumber);
    }

    @When("User clicks \"Update Profile\" to clean up")
    public void userClicksUpdateProfileToCleanUp(){
        updateContactInfoPage.clickUpdateProfile();
    }

    @When("User captures the Phone # after cleanup")
    public void userCapturesThePhoneNumberAfterCleanup(){
        phoneNumberAfterCleanup = updateContactInfoPage.getPhoneNumber();
    }

    @Then("the profile form should have been pre-filled with customer details")
    public void theProfileFormShouldHaveBeenPreFilledWithCustomerDetails(){
        Assert.assertTrue(customerDetailsPreFilled,
            "Expected all customer contact fields to be pre-filled");
    }

    @Then("the profile update confirmation should be shown")
    public void theProfileUpdateConfirmationShouldBeShown(){
        Assert.assertNotNull(profileUpdateConfirmation,
            "Expected the profile update confirmation text to be captured");
        Assert.assertFalse(profileUpdateConfirmation.isBlank(),
            "Expected non-empty profile update confirmation text");
        Assert.assertTrue(profileUpdateConfirmation.toLowerCase(Locale.ROOT).contains("updated"),
            "Expected profile update confirmation to contain 'updated' but was: "+profileUpdateConfirmation);
    }

    @Then("the saved Phone # should be {string}")
    public void theSavedPhoneNumberShouldBe(String expectedPhoneNumber){
        Assert.assertEquals(reopenedPhoneNumber, expectedPhoneNumber,
            "Phone # did not persist after reopening Update Contact Info");
    }

    @Then("the original Phone # should be restored")
    public void theOriginalPhoneNumberShouldBeRestored(){
        Assert.assertEquals(phoneNumberAfterCleanup, originalPhoneNumber,
            "Phone # was not restored to its original value after cleanup");
    }

    @After
    public void restorePhoneNumberIfScenarioFails(){
        if(!phoneNumberRemembered){
            return;
        }
        if(!updateContactInfoPage.isOnUpdateContactInfoPage()
            ||!updateContactInfoPage.isPhoneNumberFieldVisible()){
            accountsOverviewPage.clickUpdateContactInfoLink();
            updateContactInfoPage.waitForUpdateContactInfoPage();
        }
        if(!originalPhoneNumber.equals(updateContactInfoPage.getPhoneNumber())){
            updateContactInfoPage.enterPhoneNumber(originalPhoneNumber);
            updateContactInfoPage.clickUpdateProfile();
            updateContactInfoPage.waitForProfileUpdateConfirmation();
        }
    }
}
