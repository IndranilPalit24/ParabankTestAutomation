package StepDefn.TransferFundsPageStepDefn;

import Pages.AccountsOverviewPage.AccountsOverviewPage;
import Pages.FindTransactionsPage.FindTransactionsPage;
import Pages.LoginPage.LoginPage;
import Pages.TransferFundsPage.TransferFundsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.math.BigDecimal;
import java.util.List;

public class TransferFundsPageStepDefn {
    private static final String TRANSFER_COMPLETE_HEADING = "Transfer Complete!";
    private static final BigDecimal BETWEEN_ACCOUNTS_TRANSFER_AMOUNT = new BigDecimal("10.00");
    private static final String INTERNAL_ERROR_EXPECTATION = "Expected a validation message for the amount, but ParaBank showed: An internal error has occurred and has been logged.";

    private final AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage();
    private final FindTransactionsPage findTransactionsPage = new FindTransactionsPage();
    private final TransferFundsPage transferFundsPage = new TransferFundsPage();
    private final LoginPage loginPage = new LoginPage();
    private BigDecimal rememberedAvailableAmount;
    private int sourceAccountNumber;
    private int destinationAccountNumber;
    private int firstAccountNumber;
    private int secondAccountNumber;
    private BigDecimal firstAccountBalance;
    private BigDecimal secondAccountBalance;
    private String capturedTransferHeading;
    private String capturedTransferConfirmation;

    //==================== SHARED STEPS (used by positive and negative) ====================

    @When("User remembers Available Amount for the source account")
    public void userRemembersAvailableAmountForTheSourceAccount(){
        List<List<String>> accountRows = accountsOverviewPage.getAccountTableRows();
        BigDecimal highestAvailableAmount = null;
        for(List<String> row : accountRows){
            if(row.size()<3){
                continue;
            }
            int accountNumber;
            try{
                accountNumber = Integer.parseInt(row.get(0));
            }catch(NumberFormatException e){
                continue;
            }
            BigDecimal availableAmount = parseAmount(row.get(2));
            if(highestAvailableAmount==null||availableAmount.compareTo(highestAvailableAmount)>0){
                sourceAccountNumber = accountNumber;
                highestAvailableAmount = availableAmount;
            }
        }
        if(highestAvailableAmount==null){
            throw new IllegalStateException("No account with an available amount was found");
        }
        rememberedAvailableAmount = highestAvailableAmount;
        for(List<String> row : accountRows){
            if(row.size()<3){
                continue;
            }
            int accountNumber;
            try{
                accountNumber = Integer.parseInt(row.get(0));
            }catch(NumberFormatException e){
                continue;
            }
            if(accountNumber!=sourceAccountNumber){
                destinationAccountNumber = accountNumber;
                return;
            }
        }
        throw new IllegalStateException("At least two accounts are required to transfer funds");
    }

    @When("User opens the source account")
    public void userOpensTheSourceAccount(){
        accountsOverviewPage.clickAccount(sourceAccountNumber);
        accountsOverviewPage.waitForAccountActivityPage();
    }

    @When("User opens Transfer Funds from left menu")
    public void userOpensTransferFundsFromLeftMenu(){
        accountsOverviewPage.clickTransferFundsLink();
        accountsOverviewPage.waitForTransferFundsPage();
    }

    @When("User selects the source account as From Account")
    public void userSelectsTheSourceAccountAsFromAccount(){
        transferFundsPage.selectFromAccount(sourceAccountNumber);
    }

    @When("User selects the destination account as To Account")
    public void userSelectsTheDestinationAccountAsToAccount(){
        transferFundsPage.selectToAccount(destinationAccountNumber);
    }

    @When("User clicks Transfer")
    public void userClicksTransfer(){
        transferFundsPage.clickTransfer();
    }

    @When("User remembers the first two account numbers and Balance* amounts")
    public void userRemembersTheFirstTwoAccountNumbersAndBalanceAmounts(){
        List<List<String>> accountRows = accountsOverviewPage.getAccountTableRows();
        firstAccountNumber = Integer.parseInt(accountRows.get(0).get(0));
        firstAccountBalance = parseAmount(accountRows.get(0).get(1));
        secondAccountNumber = Integer.parseInt(accountRows.get(1).get(0));
        secondAccountBalance = parseAmount(accountRows.get(1).get(1));
    }

    @When("User selects the remembered first account as From Account")
    public void userSelectsTheRememberedFirstAccountAsFromAccount(){
        transferFundsPage.selectFromAccount(firstAccountNumber);
    }

    @When("User selects the remembered second account as To Account")
    public void userSelectsTheRememberedSecondAccountAsToAccount(){
        transferFundsPage.selectToAccount(secondAccountNumber);
    }

    private BigDecimal parseAmount(String amount){
        return new BigDecimal(amount.replace("$", "").replace(",", "").trim());
    }

    //==================== POSITIVE SCENARIO: transfer within available balance ====================

    @When("User enters amount {int}")
    public void userEntersAmount(int amount){
        transferFundsPage.enterAmount(BigDecimal.valueOf(amount));
    }

    @Then("User should see transfer confirmation for amount {int} from the source account to the destination account")
    public void userShouldSeeTransferConfirmationForAmountFromTheSourceAccountToTheDestinationAccount(int amount){
        transferFundsPage.waitForTransferComplete();
        String expectedMessage = "$"+BigDecimal.valueOf(amount).setScale(2).toPlainString()
            +" has been transferred from account #"+sourceAccountNumber+" to account #"+destinationAccountNumber+".";
        Assert.assertEquals(transferFundsPage.getTransferConfirmationMessage(), expectedMessage,
            "Transfer confirmation did not match");
    }

    @Then("User should see Available Amount for the source account decreased by {int}")
    public void userShouldSeeAvailableAmountForTheSourceAccountDecreasedBy(int amount){
        BigDecimal expectedAvailableAmount = rememberedAvailableAmount.subtract(BigDecimal.valueOf(amount));
        BigDecimal actualAvailableAmount = parseAmount(accountsOverviewPage.getAccountAvailableAmount(sourceAccountNumber));
        Assert.assertEquals(actualAvailableAmount.compareTo(expectedAvailableAmount), 0,
            "Available Amount did not decrease by the transferred amount");
    }

    //==================== POSITIVE SCENARIO: transfer between own accounts ====================

    @When("User selects the remembered first account in Find Transactions")
    public void userSelectsTheRememberedFirstAccountInFindTransactions(){
        findTransactionsPage.selectAccount(String.valueOf(firstAccountNumber));
    }

    @When("User captures the transfer completion heading and confirmation")
    public void userCapturesTheTransferCompletionHeadingAndConfirmation(){
        transferFundsPage.waitForTransferComplete();
        capturedTransferHeading = transferFundsPage.getTransferCompleteHeading();
        capturedTransferConfirmation = transferFundsPage.getTransferConfirmationMessage();
    }

    @Then("User should see the transfer completion heading")
    public void userShouldSeeTheTransferCompletionHeading(){
        Assert.assertEquals(capturedTransferHeading, TRANSFER_COMPLETE_HEADING,
            "Transfer completion heading did not match");
    }

    @Then("User should see the exact transfer confirmation for the remembered accounts")
    public void userShouldSeeTheExactTransferConfirmationForTheRememberedAccounts(){
        String expectedMessage = "$"+BETWEEN_ACCOUNTS_TRANSFER_AMOUNT.toPlainString()
            +" has been transferred from account #"+firstAccountNumber
            +" to account #"+secondAccountNumber+".";
        Assert.assertEquals(capturedTransferConfirmation, expectedMessage,
            "Transfer confirmation did not match the remembered accounts");
    }

    @Then("User should see the first account Balance* decreased by 10.00")
    public void userShouldSeeTheFirstAccountBalanceDecreasedByTen(){
        BigDecimal expectedBalance = firstAccountBalance.subtract(BETWEEN_ACCOUNTS_TRANSFER_AMOUNT);
        BigDecimal actualBalance = getAccountBalance(firstAccountNumber);
        Assert.assertEquals(actualBalance.compareTo(expectedBalance), 0,
            "First account Balance* did not decrease by 10.00");
    }

    @Then("User should see the second account Balance* increased by 10.00")
    public void userShouldSeeTheSecondAccountBalanceIncreasedByTen(){
        BigDecimal expectedBalance = secondAccountBalance.add(BETWEEN_ACCOUNTS_TRANSFER_AMOUNT);
        BigDecimal actualBalance = getAccountBalance(secondAccountNumber);
        Assert.assertEquals(actualBalance.compareTo(expectedBalance), 0,
            "Second account Balance* did not increase by 10.00");
    }

    private BigDecimal getAccountBalance(int accountNumber){
        for(List<String> row : accountsOverviewPage.getAccountTableRows()){
            if(row.get(0).equals(String.valueOf(accountNumber))){
                return parseAmount(row.get(1));
            }
        }
        throw new IllegalStateException("Account "+accountNumber+" was not found in Accounts Overview");
    }

    //==================== NEGATIVE SCENARIO: transfer above available balance ====================

    @When("User enters an amount equal to the remembered Available Amount plus {int}")
    public void userEntersAnAmountEqualToTheRememberedAvailableAmountPlus(int amount){
        transferFundsPage.enterAmount(rememberedAvailableAmount.add(BigDecimal.valueOf(amount)));
    }

    @Then("User should see the over-available transfer was rejected")
    public void userShouldSeeTheOverAvailableTransferWasRejected(){
        boolean transferCompleted = transferFundsPage.isTransferCompleteVisible();
        String outcome = transferCompleted
            ? transferFundsPage.getTransferConfirmationMessage()
            : "No transfer completion was shown.";
        Assert.assertFalse(transferCompleted,
            "Expected the over-available transfer to be rejected, but ParaBank displayed: "+outcome);
    }

    //==================== NEGATIVE SCENARIO: transfer with an empty or non-numeric amount ====================

    @When("User leaves the transfer amount empty")
    public void userLeavesTheTransferAmountEmpty(){
        transferFundsPage.enterAmountText("");
    }

    @When("User enters the non-numeric transfer amount {string}")
    public void userEntersTheNonNumericTransferAmount(String amount){
        transferFundsPage.enterAmountText(amount);
    }

    @Then("the transfer should not be completed")
    public void theTransferShouldNotBeCompleted(){
        Assert.assertFalse(transferFundsPage.isTransferCompleteVisible(),
            "Expected no transfer for an invalid amount, but Transfer Complete! was shown");
    }

    @Then("User should not see the internal error message")
    public void userShouldNotSeeTheInternalErrorMessage(){
        Assert.assertFalse(loginPage.isInternalErrorMessageShown(), INTERNAL_ERROR_EXPECTATION);
    }
}
