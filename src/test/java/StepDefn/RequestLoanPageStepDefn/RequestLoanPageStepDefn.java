package StepDefn.RequestLoanPageStepDefn;

import Pages.AccountsOverviewPage.AccountsOverviewPage;
import Pages.RequestLoanPage.RequestLoanPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class RequestLoanPageStepDefn {
    private final RequestLoanPage requestLoanPage = new RequestLoanPage();
    private final AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage();
    private static final String EXPECTED_HEADING = "Loan Request Processed";
    private static final String EXPECTED_LOAN_PROVIDER = "Wealth Securities Dynamic Loans (WSDL)";
    private static final String EXPECTED_LOAN_STATUS = "Approved";
    private static final String EXPECTED_APPROVAL_MESSAGE = "Congratulations, your loan has been approved.";
    private static final String EXPECTED_DENIAL_HEADING = "Loan Request Processed";
    private static final String EXPECTED_DENIED_LOAN_STATUS = "Denied";
    private static final String EXPECTED_DENIAL_MESSAGE = "We cannot grant a loan in that amount with your available funds.";
    private static final String EXPECTED_EMPTY_FORM_ERROR_HEADING = "Error!";
    private static final String EXPECTED_EMPTY_FORM_ERROR_MESSAGE = "An internal error has occurred and has been logged.";
    private static final String NEW_ACCOUNT_NUMBER_PREFIX = "Your new account number:";
    private String loanOutcomeErrorMessage = "";
    private String loanResultHeading = "";
    private String loanProvider = "";
    private String loanStatus = "";
    private String approvalMessage = "";
    private String denialMessage = "";
    private String loanAccountNumber = "";
    private String loanAccountNumberConfirmation = "";
    private String emptyFormErrorHeading = "";
    private String emptyFormErrorMessage = "";
    private String emptyFormActualOutcome = "";

    //==================== SHARED STEPS (used by positive and negative) ====================

    @When("User clicks \"Request Loan\" in Account Services")
    public void userClicksRequestLoanInAccountServices(){
        accountsOverviewPage.clickRequestLoanLink();
    }

    @When("User enters loan amount {int}")
    public void userEntersLoanAmount(int loanAmount){
        requestLoanPage.enterLoanAmount(loanAmount);
    }

    @When("User enters down payment {int}")
    public void userEntersDownPayment(int downPayment){
        requestLoanPage.enterDownPayment(downPayment);
    }

    @When("User selects the first available funding account")
    public void userSelectsTheFirstAvailableFundingAccount(){
        requestLoanPage.selectFirstFundingAccount();
    }

    @When("User clicks \"Apply Now\"")
    public void userClicksApplyNow(){
        requestLoanPage.clickApplyNow();
        loanResultHeading = requestLoanPage.getLoanOutcomeHeading();
        if(!EXPECTED_HEADING.equals(loanResultHeading)){
            loanOutcomeErrorMessage = requestLoanPage.getLoanOutcomeErrorMessage();
            return;
        }
        loanProvider = requestLoanPage.getLoanProvider();
        loanStatus = requestLoanPage.getLoanStatus();
        if(EXPECTED_LOAN_STATUS.equals(loanStatus)){
            approvalMessage = requestLoanPage.getApprovalMessage();
            loanAccountNumber = requestLoanPage.getNewLoanAccountNumber();
            loanAccountNumberConfirmation = requestLoanPage.getNewLoanAccountNumberConfirmation();
        }else if(EXPECTED_DENIED_LOAN_STATUS.equals(loanStatus)){
            denialMessage = requestLoanPage.getDenialMessage();
        }
    }

    //==================== POSITIVE SCENARIO: approved loan request ====================

    @Then("User should see the \"Loan Request Processed\" heading")
    public void userShouldSeeTheLoanRequestProcessedHeading(){
        accountsOverviewPage.waitForAccountsOverviewPage();
        Assert.assertEquals(loanResultHeading, EXPECTED_HEADING,
            "Loan request result heading did not match; actual error was: "+loanOutcomeErrorMessage);
    }

    @Then("User should see the loan provider {string}")
    public void userShouldSeeTheLoanProvider(String expectedLoanProvider){
        Assert.assertEquals(expectedLoanProvider, EXPECTED_LOAN_PROVIDER,
            "Loan provider expectation in the feature did not match");
        Assert.assertEquals(loanProvider, expectedLoanProvider,
            "Loan provider did not match");
    }

    @Then("User should see the loan status \"Approved\"")
    public void userShouldSeeTheLoanStatusApproved(){
        Assert.assertEquals(loanStatus, EXPECTED_LOAN_STATUS,
            "Loan request status was not approved");
    }

    @Then("User should see the approval message \"Congratulations, your loan has been approved.\"")
    public void userShouldSeeTheApprovalMessageCongratulationsYourLoanHasBeenApproved(){
        Assert.assertEquals(approvalMessage, EXPECTED_APPROVAL_MESSAGE,
            "Loan approval message did not match");
    }

    @Then("User should see the new loan account number confirmation")
    public void userShouldSeeTheNewLoanAccountNumberConfirmation(){
        Assert.assertEquals(loanAccountNumberConfirmation, NEW_ACCOUNT_NUMBER_PREFIX+" "+loanAccountNumber,
            "New loan account number confirmation did not contain the linked account number");
    }

    @Then("the new loan account should be listed in Accounts Overview")
    public void theNewLoanAccountShouldBeListedInAccountsOverview(){
        boolean loanAccountListed = accountsOverviewPage.getAccountTableRows().stream()
            .anyMatch(row -> !row.isEmpty()&&loanAccountNumber.equals(row.get(0)));
        Assert.assertTrue(loanAccountListed,
            "Expected new loan account "+loanAccountNumber+" to be listed in Accounts Overview");
    }

    //==================== NEGATIVE SCENARIO: denied loan request ====================

    @Then("User should see the denied loan request heading")
    public void userShouldSeeTheDeniedLoanRequestHeading(){
        Assert.assertEquals(loanResultHeading, EXPECTED_DENIAL_HEADING,
            "Denied loan request result heading did not match; actual error was: "+loanOutcomeErrorMessage);
    }

    @Then("User should see the loan status \"Denied\"")
    public void userShouldSeeTheLoanStatusDenied(){
        Assert.assertEquals(loanStatus, EXPECTED_DENIED_LOAN_STATUS,
            "Loan request status was not denied");
    }

    @Then("User should see the denial message \"We cannot grant a loan in that amount with your available funds.\"")
    public void userShouldSeeTheDenialMessageWeCannotGrantALoanInThatAmountWithYourAvailableFunds(){
        Assert.assertEquals(denialMessage, EXPECTED_DENIAL_MESSAGE,
            "Loan denial message did not match");
    }

    //==================== NEGATIVE SCENARIO: empty loan request ====================

    @When("User clears the Loan Amount and Down Payment fields")
    public void userClearsTheLoanAmountAndDownPaymentFields(){
        requestLoanPage.clearLoanAmountAndDownPayment();
    }

    @When("User submits the empty loan request")
    public void userSubmitsTheEmptyLoanRequest(){
        requestLoanPage.submitEmptyLoanRequest();
        emptyFormErrorHeading = requestLoanPage.getEmptyLoanErrorHeading();
        emptyFormErrorMessage = requestLoanPage.getEmptyLoanErrorMessage();
        emptyFormActualOutcome = emptyFormErrorHeading+" — "+emptyFormErrorMessage;
    }

    @Then("User should see the empty submission error outcome")
    public void userShouldSeeTheEmptySubmissionErrorOutcome(){
        requestLoanPage.waitForEmptyLoanError();
        Assert.assertEquals(emptyFormActualOutcome,
            EXPECTED_EMPTY_FORM_ERROR_HEADING+" — "+EXPECTED_EMPTY_FORM_ERROR_MESSAGE,
            "Observed empty submission outcome did not match the recorded ParaBank error");
    }

    @Then("User should see validation feedback for Loan Amount")
    public void userShouldSeeValidationFeedbackForLoanAmount(){
        requestLoanPage.waitForEmptyLoanError();
        Assert.assertFalse(requestLoanPage.getLoanAmountValidationFeedback().isEmpty(),
            "Expected Loan Amount validation feedback, but actual result was: "+emptyFormActualOutcome);
    }

    @Then("User should see validation feedback for Down Payment")
    public void userShouldSeeValidationFeedbackForDownPayment(){
        requestLoanPage.waitForEmptyLoanError();
        Assert.assertFalse(requestLoanPage.getDownPaymentValidationFeedback().isEmpty(),
            "Expected Down Payment validation feedback, but actual result was: "+emptyFormActualOutcome);
    }

    @Then("no loan should be processed for the empty request")
    public void noLoanShouldBeProcessedForTheEmptyRequest(){
        requestLoanPage.waitForEmptyLoanError();
        Assert.assertFalse(requestLoanPage.isLoanRequestProcessedVisible(),
            "Expected no loan to be processed, but actual result was: "+emptyFormActualOutcome);
    }
}
