package Pages.RegisterPage;

import DriverManager.PlaywrightManager;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.util.ArrayList;
import java.util.List;

public class RegisterPage {
    private final Page page = PlaywrightManager.getPage();
    //Register inputs have no label element (labels are <b> text in a table), using their ids
    private final Locator firstNameField = page.locator("[id='customer.firstName']");
    private final Locator lastNameField = page.locator("[id='customer.lastName']");
    private final Locator addressField = page.locator("[id='customer.address.street']");
    private final Locator cityField = page.locator("[id='customer.address.city']");
    private final Locator stateField = page.locator("[id='customer.address.state']");
    private final Locator zipCodeField = page.locator("[id='customer.address.zipCode']");
    private final Locator ssnField = page.locator("[id='customer.ssn']");
    private final Locator usernameField = page.locator("[id='customer.username']");
    private final Locator passwordField = page.locator("[id='customer.password']");
    private final Locator confirmPasswordField = page.locator("#repeatedPassword");
    private final Locator registerButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Register"));
    private final Locator welcomeHeading = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Welcome"));
    private final Locator accountCreatedMessage = page.getByText("Your account was created successfully. You are now logged in.");
    //Field errors have no role or label, using the error class scoped to the right panel
    private final Locator fieldErrorMessages = page.locator("#rightPanel span.error");
    //Single field errors have no role or label, using their ids
    private final Locator phoneNumberErrorMessage = page.locator("[id='customer.phoneNumber.errors']");
    private final Locator confirmPasswordErrorMessage = page.locator("[id='repeatedPassword.errors']");
    private final Locator usernameErrorMessage = page.locator("[id='customer.username.errors']");

    public void waitForRegisterPage(){
        page.waitForURL("**/register.htm*");
    }

    public void enterFirstName(String firstName){
        firstNameField.fill(firstName);
    }

    public void enterLastName(String lastName){
        lastNameField.fill(lastName);
    }

    public void enterAddress(String address){
        addressField.fill(address);
    }

    public void enterCity(String city){
        cityField.fill(city);
    }

    public void enterState(String state){
        stateField.fill(state);
    }

    public void enterZipCode(String zipCode){
        zipCodeField.fill(zipCode);
    }

    public void enterSsn(String ssn){
        ssnField.fill(ssn);
    }

    public void enterUsername(String username){
        usernameField.fill(username);
    }

    public void enterPassword(String password){
        passwordField.fill(password);
    }

    public void enterConfirmPassword(String confirmPassword){
        confirmPasswordField.fill(confirmPassword);
    }

    public void clickRegister(){
        //Submit button: wait until visible before clicking
        registerButton.waitFor();
        registerButton.click();
    }

    public void waitForAccountCreated(){
        accountCreatedMessage.waitFor();
    }

    public String getWelcomeHeading(){
        welcomeHeading.waitFor();
        return welcomeHeading.textContent().trim();
    }

    public String getAccountCreatedMessage(){
        accountCreatedMessage.waitFor();
        return accountCreatedMessage.textContent().trim();
    }

    public List<String> getFieldErrorMessages(){
        fieldErrorMessages.first().waitFor();
        List<String> errorMessages = new ArrayList<>();
        for(String errorText : fieldErrorMessages.allTextContents()){
            errorMessages.add(errorText.trim());
        }
        return errorMessages;
    }

    public boolean isPhoneNumberErrorShown(){
        return phoneNumberErrorMessage.isVisible();
    }

    public String getConfirmPasswordErrorMessage(){
        confirmPasswordErrorMessage.waitFor();
        return confirmPasswordErrorMessage.textContent().trim();
    }

    public String getUsernameErrorMessage(){
        usernameErrorMessage.waitFor();
        return usernameErrorMessage.textContent().trim();
    }
}
