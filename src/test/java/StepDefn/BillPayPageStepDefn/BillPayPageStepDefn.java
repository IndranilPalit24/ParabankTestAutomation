package StepDefn.BillPayPageStepDefn;

import Pages.AccountsOverviewPage.AccountsOverviewPage;
import Pages.BillPayPage.BillPayPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.math.BigDecimal;
import java.util.List;

public class BillPayPageStepDefn {
    private static final String BILL_PAYMENT_COMPLETE_HEADING = "Bill Payment Complete";
    private static final String BILL_PAYMENT_CONFIRMATION_PREFIX = "Bill Payment to Electric Co in the amount of $5.00 from account ";
    private static final String BILL_PAYMENT_CONFIRMATION_SUFFIX = " was successful.";
    private static final String ADDITIONAL_BILL_PAYMENT_SUCCESS_MESSAGE = "See Account Activity for more details.";
    private static final BigDecimal PAYMENT_AMOUNT = new BigDecimal("5.00");
    private static final String ACCOUNT_MISMATCH_MESSAGE = "The account numbers do not match.";
    private static final List<String> REQUIRED_FIELD_MESSAGES = List.of(
        "Payee name is required.",
        "Address is required.",
        "City is required.",
        "State is required.",
        "Zip Code is required.",
        "Phone number is required.",
        "Account number is required.",
        "Account number is required.",
        "The amount cannot be empty.");

    private final AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage();
    private final BillPayPage billPayPage = new BillPayPage();
    private String fundingAccountId;
    private BigDecimal fundingAccountBalance;
    private String capturedBillPaymentHeading;
    private String capturedBillPaymentConfirmation;
    private String capturedAdditionalSuccessMessage;

    //==================== SHARED STEPS (used by positive and negative) ====================

    @When("User clicks \"Bill Pay\" in Account Services")
    public void userClicksBillPayInAccountServices(){
        accountsOverviewPage.clickBillPayLink();
        billPayPage.waitForBillPayPage();
    }

    @When("User enters payee name {string}")
    public void userEntersPayeeName(String payeeName){
        billPayPage.enterPayeeName(payeeName);
    }

    @When("User enters payee street address {string}")
    public void userEntersPayeeStreetAddress(String streetAddress){
        billPayPage.enterPayeeStreetAddress(streetAddress);
    }

    @When("User enters payee city {string}")
    public void userEntersPayeeCity(String city){
        billPayPage.enterPayeeCity(city);
    }

    @When("User enters payee state {string}")
    public void userEntersPayeeState(String state){
        billPayPage.enterPayeeState(state);
    }

    @When("User enters payee zip code {string}")
    public void userEntersPayeeZipCode(String zipCode){
        billPayPage.enterPayeeZipCode(zipCode);
    }

    @When("User enters payee phone number {string}")
    public void userEntersPayeePhoneNumber(String phoneNumber){
        billPayPage.enterPayeePhoneNumber(phoneNumber);
    }

    @When("User enters payee account number {string}")
    public void userEntersPayeeAccountNumber(String accountNumber){
        billPayPage.enterPayeeAccountNumber(accountNumber);
    }

    @When("User enters payee account verification number {string}")
    public void userEntersPayeeAccountVerificationNumber(String accountVerificationNumber){
        billPayPage.enterPayeeAccountVerificationNumber(accountVerificationNumber);
    }

    @When("User enters payment amount {int}")
    public void userEntersPaymentAmount(int amount){
        billPayPage.enterPaymentAmount(BigDecimal.valueOf(amount));
    }

    @When("User clicks Send Payment")
    public void userClicksSendPayment(){
        billPayPage.clickSendPayment();
    }

    private BigDecimal parseAmount(String amount){
        return new BigDecimal(amount.replace("$", "").replace(",", "").trim());
    }

    //==================== POSITIVE SCENARIO: pay a bill to a valid payee ====================

    @When("User remembers an Accounts Overview account with at least $5.00 available")
    public void userRemembersAnAccountsOverviewAccountWithAtLeastFiveAvailable(){
        List<List<String>> accountRows = accountsOverviewPage.getAccountTableRows();
        for(List<String> row : accountRows){
            if(row.size()<3){
                continue;
            }
            try{
                Integer.parseInt(row.get(0));
            }catch(NumberFormatException e){
                continue;
            }
            BigDecimal availableAmount = parseAmount(row.get(2));
            if(availableAmount.compareTo(PAYMENT_AMOUNT)>=0){
                fundingAccountId = row.get(0);
                fundingAccountBalance = parseAmount(row.get(1));
                return;
            }
        }
        throw new IllegalStateException("No account has at least $5.00 available for bill payment");
    }

    @When("User selects the remembered Accounts Overview account as From Account")
    public void userSelectsTheRememberedAccountsOverviewAccountAsFromAccount(){
        billPayPage.selectFromAccount(fundingAccountId);
    }

    @When("User captures the bill payment completion heading and confirmation")
    public void userCapturesTheBillPaymentCompletionHeadingAndConfirmation(){
        capturedBillPaymentHeading = billPayPage.getBillPaymentCompleteHeading();
        capturedBillPaymentConfirmation = billPayPage.getBillPaymentConfirmation();
    }

    @When("User captures the additional bill payment success message")
    public void userCapturesTheAdditionalBillPaymentSuccessMessage(){
        capturedAdditionalSuccessMessage = billPayPage.getAdditionalSuccessMessage();
    }

    @Then("User should see the Bill Payment Complete heading")
    public void userShouldSeeTheBillPaymentCompleteHeading(){
        Assert.assertEquals(capturedBillPaymentHeading, BILL_PAYMENT_COMPLETE_HEADING,
            "Bill Payment Complete heading did not match");
    }

    @Then("User should see the exact Bill Pay confirmation for the selected Accounts Overview account")
    public void userShouldSeeTheExactBillPayConfirmationForTheSelectedAccountsOverviewAccount(){
        String expectedConfirmation = BILL_PAYMENT_CONFIRMATION_PREFIX+fundingAccountId
            +BILL_PAYMENT_CONFIRMATION_SUFFIX;
        Assert.assertEquals(capturedBillPaymentConfirmation, expectedConfirmation,
            "Bill Pay confirmation did not name the selected Accounts Overview account");
    }

    @Then("User should see the additional bill payment success message")
    public void userShouldSeeTheAdditionalBillPaymentSuccessMessage(){
        Assert.assertEquals(capturedAdditionalSuccessMessage, ADDITIONAL_BILL_PAYMENT_SUCCESS_MESSAGE,
            "Additional Bill Pay success message did not match");
    }

    @Then("User should see the selected Accounts Overview account Balance* decreased by $5.00")
    public void userShouldSeeTheSelectedAccountsOverviewAccountBalanceDecreasedByFive(){
        BigDecimal expectedBalance = fundingAccountBalance.subtract(PAYMENT_AMOUNT);
        BigDecimal actualBalance = getAccountBalance(fundingAccountId);
        Assert.assertEquals(actualBalance.compareTo(expectedBalance), 0,
            "Selected Accounts Overview account Balance* did not decrease by $5.00");
    }

    private BigDecimal getAccountBalance(String accountId){
        for(List<String> row : accountsOverviewPage.getAccountTableRows()){
            if(row.get(0).equals(accountId)){
                return parseAmount(row.get(1));
            }
        }
        throw new IllegalStateException("Account "+accountId+" was not found in Accounts Overview");
    }

    //==================== NEGATIVE SCENARIO: bill pay with all fields empty ====================

    @Then("User should see the required message for each bill pay field")
    public void userShouldSeeTheRequiredMessageForEachBillPayField(){
        Assert.assertEquals(billPayPage.getVisibleValidationMessages(), REQUIRED_FIELD_MESSAGES,
            "Required field messages on Bill Pay did not match");
    }

    //==================== NEGATIVE SCENARIO: account numbers do not match ====================

    @Then("User should see the account numbers do not match message")
    public void userShouldSeeTheAccountNumbersDoNotMatchMessage(){
        Assert.assertEquals(billPayPage.getAccountMismatchMessage(), ACCOUNT_MISMATCH_MESSAGE,
            "Account mismatch message did not match");
    }

    @Then("no bill payment should be completed")
    public void noBillPaymentShouldBeCompleted(){
        Assert.assertFalse(billPayPage.isBillPaymentCompleteVisible(),
            "Expected no bill payment, but Bill Payment Complete was shown");
    }
}
