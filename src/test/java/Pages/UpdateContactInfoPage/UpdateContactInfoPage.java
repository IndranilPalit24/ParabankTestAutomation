package Pages.UpdateContactInfoPage;

import DriverManager.PlaywrightManager;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.util.Locale;
import java.util.stream.Collectors;

public class UpdateContactInfoPage {
    private final Page page = PlaywrightManager.getPage();
    //Profile fields have no accessible names in the saved page snapshot, using customer field names
    private final Locator firstNameField = page.locator("input[name='customer.firstName']");
    private final Locator lastNameField = page.locator("input[name='customer.lastName']");
    private final Locator streetAddressField = page.locator("input[name='customer.address.street']");
    private final Locator cityField = page.locator("input[name='customer.address.city']");
    private final Locator stateField = page.locator("input[name='customer.address.state']");
    private final Locator zipCodeField = page.locator("input[name='customer.address.zipCode']");
    private final Locator phoneNumberField = page.locator("input[name='customer.phoneNumber']");
    private final Locator updateProfileButton = page.getByRole(AriaRole.BUTTON,
        new Page.GetByRoleOptions().setName("Update Profile"));
    private final Locator rightPanel = page.locator("#rightPanel");
    private final Locator profileUpdatedHeading = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Profile Updated"));

    public void waitForUpdateContactInfoPage(){
        page.waitForURL("**/updateprofile.htm");
        firstNameField.waitFor();
        phoneNumberField.waitFor();
    }

    public boolean areCustomerDetailsPreFilled(){
        waitForUpdateContactInfoPage();
        return hasValue(firstNameField)&&hasValue(lastNameField)&&hasValue(streetAddressField)
            &&hasValue(cityField)&&hasValue(stateField)&&hasValue(zipCodeField)&&hasValue(phoneNumberField);
    }

    public String getPhoneNumber(){
        phoneNumberField.waitFor();
        return phoneNumberField.inputValue();
    }

    public boolean isPhoneNumberFieldVisible(){
        return phoneNumberField.isVisible();
    }

    public void enterPhoneNumber(String phoneNumber){
        phoneNumberField.fill(phoneNumber);
    }

    public void clickUpdateProfile(){
        //Submit button: wait until visible before clicking
        updateProfileButton.waitFor();
        updateProfileButton.click();
    }

    public void waitForProfileUpdateConfirmation(){
        profileUpdatedHeading.waitFor();
    }

    public String getProfileUpdateConfirmation(){
        waitForProfileUpdateConfirmation();
        return rightPanel.innerText().lines()
            .filter(line -> line.toLowerCase(Locale.ROOT).contains("updated"))
            .collect(Collectors.joining("\n")).trim();
    }

    public boolean isOnUpdateContactInfoPage(){
        return page.url().contains("updateprofile.htm");
    }

    private boolean hasValue(Locator field){
        return !field.inputValue().trim().isEmpty();
    }
}
