package StepDefn.AccountActivityPageStepDefn;

import Pages.AccountActivityPage.AccountActivityPage;
import Pages.OpenAccountPage.OpenAccountPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

public class AccountActivityPageStepDefn {
    private final AccountActivityPage accountActivityPage = new AccountActivityPage();
    private final OpenAccountPage openAccountPage = new OpenAccountPage();
    private static final String ACCOUNT_DETAILS_HEADING = "Account Details";
    private static final String ACCOUNT_TYPE = "SAVINGS";
    private static final String ACCOUNT_BALANCE = "$100.00";
    private static final String TRANSACTION_DESCRIPTION = "Funds Transfer Received";
    private static final String TRANSACTION_CREDIT = "$100.00";
    private static final String ACTIVITY_PERIOD_OPTION_LABELS = "All,January,February,March,April,May,"
        +"June,July,August,September,October,November,December";
    private static final String TRANSACTION_TYPE_OPTION_LABELS = "All,Credit,Debit";
    private static final DateTimeFormatter TRANSACTION_DATE_FORMAT = DateTimeFormatter.ofPattern("MM-dd-yyyy");
    private String newAccountId;

    //==================== POSITIVE SCENARIO: account activity ====================

    @When("User opens the new account number link on the confirmation page")
    public void userOpensTheNewAccountNumberLinkOnTheConfirmationPage(){
        newAccountId = openAccountPage.getNewAccountNumber();
        openAccountPage.clickNewAccountNumberLink();
    }

    @Then("User sees the Account Details heading")
    public void userSeesTheAccountDetailsHeading(){
        openAccountPage.waitForAccountActivityPage();
        Assert.assertEquals(accountActivityPage.getAccountDetailsHeading(), ACCOUNT_DETAILS_HEADING,
            "Account Activity page heading did not match");
    }

    @Then("User sees the account number matches the newly opened account")
    public void userSeesTheAccountNumberMatchesTheNewlyOpenedAccount(){
        Assert.assertEquals(accountActivityPage.getAccountNumber(), newAccountId,
            "Account Activity page account number did not match the newly opened account");
    }

    @Then("User sees the account type is SAVINGS")
    public void userSeesTheAccountTypeIsSAVINGS(){
        Assert.assertEquals(accountActivityPage.getAccountType(), ACCOUNT_TYPE,
            "New account type was not SAVINGS");
    }

    @Then("User sees the account balance is $100.00")
    public void userSeesTheAccountBalanceIs10000(){
        Assert.assertEquals(accountActivityPage.getBalance(), ACCOUNT_BALANCE,
            "New account balance was not $100.00");
    }

    @Then("User sees the available balance is $100.00")
    public void userSeesTheAvailableBalanceIs10000(){
        Assert.assertEquals(accountActivityPage.getAvailableBalance(), ACCOUNT_BALANCE,
            "New account available balance was not $100.00");
    }

    @Then("User sees Activity Period options for All and every month")
    public void userSeesActivityPeriodOptionsForAllAndEveryMonth(){
        List<String> expectedOptions = Arrays.asList(ACTIVITY_PERIOD_OPTION_LABELS.split(","));
        Assert.assertEquals(accountActivityPage.getActivityPeriodOptions(), expectedOptions,
            "Activity Period options did not include All and every month");
    }

    @Then("User sees transaction Type options for All, Credit, and Debit")
    public void userSeesTransactionTypeOptionsForAllCreditAndDebit(){
        Assert.assertEquals(accountActivityPage.getTransactionTypeOptions(),
            Arrays.asList(TRANSACTION_TYPE_OPTION_LABELS.split(",")),
            "Transaction Type options did not match All, Credit, and Debit");
    }

    @Then("User sees exactly one transaction")
    public void userSeesExactlyOneTransaction(){
        Assert.assertEquals(accountActivityPage.getTransactionRows().size(), 1,
            "Expected exactly one transaction for the newly opened account");
    }

    @Then("User sees the transaction date is today")
    public void userSeesTheTransactionDateIsToday(){
        String today = LocalDate.now().format(TRANSACTION_DATE_FORMAT);
        Assert.assertEquals(getTransactionCell(0), today,
            "Transaction date did not match today's date");
    }

    @Then("User sees the transaction description is Funds Transfer Received")
    public void userSeesTheTransactionDescriptionIsFundsTransferReceived(){
        Assert.assertEquals(getTransactionCell(1), TRANSACTION_DESCRIPTION,
            "Transaction description did not match Funds Transfer Received");
    }

    @Then("User sees the transaction Debit is blank")
    public void userSeesTheTransactionDebitIsBlank(){
        Assert.assertEquals(getTransactionCell(2), "",
            "Expected the transaction Debit amount to be blank");
    }

    @Then("User sees the transaction Credit is $100.00")
    public void userSeesTheTransactionCreditIs10000(){
        Assert.assertEquals(getTransactionCell(3), TRANSACTION_CREDIT,
            "Transaction Credit amount was not $100.00");
    }

    private String getTransactionCell(int columnIndex){
        return accountActivityPage.getTransactionRows().get(0).get(columnIndex);
    }
}
