package StepDefn.RegisterPageStepDefn;

import Pages.AccountsOverviewPage.AccountsOverviewPage;
import Pages.LoginPage.LoginPage;
import Pages.RegisterPage.RegisterPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.List;

public class RegisterPageStepDefn {
    private static final String WELCOME_HEADING_PREFIX = "Welcome ";
    private static final String ACCOUNT_CREATED_MESSAGE = "Your account was created successfully. You are now logged in.";
    private static final String PASSWORDS_DID_NOT_MATCH_MESSAGE = "Passwords did not match.";
    private static final String USERNAME_ALREADY_EXISTS_MESSAGE = "This username already exists.";
    private static final List<String> REQUIRED_FIELD_MESSAGES = List.of(
        "First name is required.",
        "Last name is required.",
        "Address is required.",
        "City is required.",
        "State is required.",
        "Zip Code is required.",
        "Social Security Number is required.",
        "Username is required.",
        "Password is required.",
        "Password confirmation is required.");
    //Fake test data, only used to create the throwaway user for the duplicate username check
    private static final String TEST_FIRST_NAME = "Test";
    private static final String TEST_LAST_NAME = "User";
    private static final String TEST_ADDRESS = "1 Test Street";
    private static final String TEST_CITY = "Pune";
    private static final String TEST_STATE = "MH";
    private static final String TEST_ZIP_CODE = "411001";
    private static final String TEST_SSN = "123-45-6789";
    private static final String TEST_PASSWORD = "Test@123";

    private final LoginPage loginPage = new LoginPage();
    private final RegisterPage registerPage = new RegisterPage();
    private final AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage();
    private String registeredUsername;

    //==================== SHARED STEPS (used by positive and negative) ====================

    @When("User clicks \"Register\" in Customer Login")
    public void userClicksRegisterInCustomerLogin(){
        loginPage.clickRegisterLink();
        registerPage.waitForRegisterPage();
    }

    @When("User enters registration first name {string}")
    public void userEntersRegistrationFirstName(String firstName){
        registerPage.enterFirstName(firstName);
    }

    @When("User enters registration last name {string}")
    public void userEntersRegistrationLastName(String lastName){
        registerPage.enterLastName(lastName);
    }

    @When("User enters registration address {string}")
    public void userEntersRegistrationAddress(String address){
        registerPage.enterAddress(address);
    }

    @When("User enters registration city {string}")
    public void userEntersRegistrationCity(String city){
        registerPage.enterCity(city);
    }

    @When("User enters registration state {string}")
    public void userEntersRegistrationState(String state){
        registerPage.enterState(state);
    }

    @When("User enters registration zip code {string}")
    public void userEntersRegistrationZipCode(String zipCode){
        registerPage.enterZipCode(zipCode);
    }

    @When("User enters registration SSN {string}")
    public void userEntersRegistrationSsn(String ssn){
        registerPage.enterSsn(ssn);
    }

    @When("User enters a new unique registration username")
    public void userEntersANewUniqueRegistrationUsername(){
        //Timestamp keeps the username unique on the shared demo server
        registeredUsername = "user"+System.currentTimeMillis();
        registerPage.enterUsername(registeredUsername);
    }

    @When("User enters registration password {string}")
    public void userEntersRegistrationPassword(String password){
        registerPage.enterPassword(password);
    }

    @When("User enters registration confirm password {string}")
    public void userEntersRegistrationConfirmPassword(String confirmPassword){
        registerPage.enterConfirmPassword(confirmPassword);
    }

    @When("User clicks the Register button")
    public void userClicksTheRegisterButton(){
        registerPage.clickRegister();
    }

    //==================== POSITIVE SCENARIO: register a new user ====================

    @Then("User should see the welcome heading for the new username")
    public void userShouldSeeTheWelcomeHeadingForTheNewUsername(){
        registerPage.waitForAccountCreated();
        Assert.assertEquals(registerPage.getWelcomeHeading(), WELCOME_HEADING_PREFIX+registeredUsername,
            "Welcome heading did not name the new username");
    }

    @Then("User should see the account created message")
    public void userShouldSeeTheAccountCreatedMessage(){
        Assert.assertEquals(registerPage.getAccountCreatedMessage(), ACCOUNT_CREATED_MESSAGE,
            "Account created message did not match");
    }

    //==================== NEGATIVE SCENARIO: register with all fields empty ====================

    @Then("User should see the required message for each registration field")
    public void userShouldSeeTheRequiredMessageForEachRegistrationField(){
        Assert.assertEquals(registerPage.getFieldErrorMessages(), REQUIRED_FIELD_MESSAGES,
            "Required field messages on Register did not match");
    }

    @Then("User should not see a required message for Phone #")
    public void userShouldNotSeeARequiredMessageForPhone(){
        Assert.assertFalse(registerPage.isPhoneNumberErrorShown(),
            "Phone # is optional but a required message was shown");
    }

    //==================== NEGATIVE SCENARIO: passwords do not match ====================

    @Then("User should see the passwords did not match message")
    public void userShouldSeeThePasswordsDidNotMatchMessage(){
        Assert.assertEquals(registerPage.getConfirmPasswordErrorMessage(), PASSWORDS_DID_NOT_MATCH_MESSAGE,
            "Password mismatch message did not match");
    }

    //==================== NEGATIVE SCENARIO: username already exists ====================

    @Given("a new user is already registered and logged out")
    public void aNewUserIsAlreadyRegisteredAndLoggedOut(){
        //Registers a throwaway user so the test never depends on (or overwrites) the config.properties user
        registeredUsername = "user"+System.currentTimeMillis();
        loginPage.clickRegisterLink();
        registerPage.waitForRegisterPage();
        registerPage.enterFirstName(TEST_FIRST_NAME);
        registerPage.enterLastName(TEST_LAST_NAME);
        registerPage.enterAddress(TEST_ADDRESS);
        registerPage.enterCity(TEST_CITY);
        registerPage.enterState(TEST_STATE);
        registerPage.enterZipCode(TEST_ZIP_CODE);
        registerPage.enterSsn(TEST_SSN);
        registerPage.enterUsername(registeredUsername);
        registerPage.enterPassword(TEST_PASSWORD);
        registerPage.enterConfirmPassword(TEST_PASSWORD);
        registerPage.clickRegister();
        registerPage.waitForAccountCreated();
        accountsOverviewPage.clickLogOut();
        accountsOverviewPage.waitForLogoutPage();
    }

    @When("User enters the already registered username")
    public void userEntersTheAlreadyRegisteredUsername(){
        registerPage.enterUsername(registeredUsername);
    }

    @Then("User should see the username already exists message")
    public void userShouldSeeTheUsernameAlreadyExistsMessage(){
        Assert.assertEquals(registerPage.getUsernameErrorMessage(), USERNAME_ALREADY_EXISTS_MESSAGE,
            "Username already exists message did not match");
    }
}
