package StepDefn.FindTransactionsPageStepDefn;

import Pages.AccountsOverviewPage.AccountsOverviewPage;
import Pages.FindTransactionsPage.FindTransactionsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class FindTransactionsPageStepDefn {
    private static final String TRANSACTION_RESULTS_HEADING = "Transaction Results";
    private static final String FUNDS_TRANSFER_SENT = "Funds Transfer Sent";
    private static final String TRANSFER_DEBIT = "$10.00";
    private static final String INVALID_TRANSACTION_ID = "Invalid transaction ID";
    private static final String INVALID_TRANSACTION_DATE = "Invalid date format";

    private final AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage();
    private final FindTransactionsPage findTransactionsPage = new FindTransactionsPage();

    //==================== SHARED STEPS (used by positive and negative) ====================

    @When("User clicks \"Find Transactions\" in Account Services")
    public void userClicksFindTransactionsInAccountServices(){
        accountsOverviewPage.clickFindTransactionsLink();
        findTransactionsPage.waitForFindTransactionsPage();
    }

    //==================== POSITIVE SCENARIO: find a transfer by amount ====================

    @When("User enters {string} in \"Find by Amount\"")
    public void userEntersValueInFindByAmount(String amount){
        findTransactionsPage.enterAmount(amount);
    }

    @When("User clicks the FIND TRANSACTIONS button under \"Find by Amount\"")
    public void userClicksTheFindTransactionsButtonUnderFindByAmount(){
        findTransactionsPage.clickFindByAmount();
    }

    @Then("User should see the Transaction Results heading")
    public void userShouldSeeTheTransactionResultsHeading(){
        findTransactionsPage.waitForTransactionResults();
        Assert.assertEquals(findTransactionsPage.getTransactionResultsHeading(),
            TRANSACTION_RESULTS_HEADING, "Transaction Results heading did not match");
    }

    @Then("User should see today's Funds Transfer Sent transaction with Debit $10.00 and blank Credit")
    public void userShouldSeeTodaysFundsTransferSentTransactionWithDebitAndBlankCredit(){
        List<List<String>> transactionRows = findTransactionsPage.getTransactionResultRows();
        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("MM-dd-yyyy"));
        Assert.assertTrue(transactionRows.contains(List.of(today, FUNDS_TRANSFER_SENT, TRANSFER_DEBIT, "")),
            "Transaction result did not match today's transfer details");
    }

    //==================== NEGATIVE SCENARIO: empty transaction ID ====================

    @When("User leaves \"Find by Transaction ID\" empty")
    public void userLeavesFindByTransactionIdEmpty(){
        findTransactionsPage.leaveTransactionIdEmpty();
    }

    @When("User clicks the FIND TRANSACTIONS button under \"Find by Transaction ID\"")
    public void userClicksTheFindTransactionsButtonUnderFindByTransactionId(){
        findTransactionsPage.clickFindById();
    }

    @Then("User should see the invalid transaction ID message")
    public void userShouldSeeTheInvalidTransactionIdMessage(){
        findTransactionsPage.waitForTransactionIdError();
        Assert.assertEquals(findTransactionsPage.getTransactionIdError(), INVALID_TRANSACTION_ID,
            "Transaction ID validation message did not match");
    }

    //==================== NEGATIVE SCENARIO: date in the wrong format ====================

    @When("User enters {string} in \"Find by Date\"")
    public void userEntersValueInFindByDate(String date){
        findTransactionsPage.enterDate(date);
    }

    @When("User clicks the FIND TRANSACTIONS button under \"Find by Date\"")
    public void userClicksTheFindTransactionsButtonUnderFindByDate(){
        findTransactionsPage.clickFindByDate();
    }

    @Then("User should see the invalid transaction date message")
    public void userShouldSeeTheInvalidTransactionDateMessage(){
        findTransactionsPage.waitForTransactionDateError();
        Assert.assertEquals(findTransactionsPage.getTransactionDateError(), INVALID_TRANSACTION_DATE,
            "Transaction date validation message did not match");
    }
}
