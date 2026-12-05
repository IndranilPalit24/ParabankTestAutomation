package StepDefn.TransferFundsPageStepDefn;

import Pages.AccountsOverviewPage.AccountsOverviewPage;
import Pages.TransferFundsPage.TransferFundsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.math.BigDecimal;

public class TransferFundsPageStepDefn {
    private static final int SOURCE_ACCOUNT = 28218;
    private static final int DESTINATION_ACCOUNT = 28107;

    private final AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage();
    private final TransferFundsPage transferFundsPage = new TransferFundsPage();
    private BigDecimal rememberedAvailableAmount;

    //==================== SHARED STEPS (used by positive and negative) ====================

    @When("User opens Accounts Overview from left menu")
    public void userOpensAccountsOverviewFromLeftMenu(){
        accountsOverviewPage.clickAccountsOverviewLink();
        accountsOverviewPage.waitForAccountsOverviewPage();
    }

    @When("User remembers Available Amount for the source account")
    public void userRemembersAvailableAmountForTheSourceAccount(){
        rememberedAvailableAmount = parseAmount(accountsOverviewPage.getSourceAvailableAmount());
    }

    @When("User opens the source account")
    public void userOpensTheSourceAccount(){
        accountsOverviewPage.clickSourceAccount();
        accountsOverviewPage.waitForAccountActivityPage();
    }

    @When("User opens Transfer Funds from left menu")
    public void userOpensTransferFundsFromLeftMenu(){
        accountsOverviewPage.clickTransferFundsLink();
        accountsOverviewPage.waitForTransferFundsPage();
    }

    @When("User selects the source account as From Account")
    public void userSelectsTheSourceAccountAsFromAccount(){
        transferFundsPage.selectFromAccount(SOURCE_ACCOUNT);
    }

    @When("User selects the destination account as To Account")
    public void userSelectsTheDestinationAccountAsToAccount(){
        transferFundsPage.selectToAccount(DESTINATION_ACCOUNT);
    }

    @When("User clicks Transfer")
    public void userClicksTransfer(){
        transferFundsPage.clickTransfer();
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
            +" has been transferred from account #"+SOURCE_ACCOUNT+" to account #"+DESTINATION_ACCOUNT+".";
        Assert.assertEquals(transferFundsPage.getTransferConfirmationMessage(), expectedMessage,
            "Transfer confirmation did not match");
    }

    @When("User enters an amount equal to the remembered Available Amount plus {int}")
    public void userEntersAnAmountEqualToTheRememberedAvailableAmountPlus(int amount){
        transferFundsPage.enterAmount(rememberedAvailableAmount.add(BigDecimal.valueOf(amount)));
    }

    @Then("User should see Available Amount for the source account decreased by {int}")
    public void userShouldSeeAvailableAmountForTheSourceAccountDecreasedBy(int amount){
        BigDecimal expectedAvailableAmount = rememberedAvailableAmount.subtract(BigDecimal.valueOf(amount));
        BigDecimal actualAvailableAmount = parseAmount(accountsOverviewPage.getSourceAvailableAmount());
        Assert.assertEquals(actualAvailableAmount.compareTo(expectedAvailableAmount), 0,
            "Available Amount did not decrease by the transferred amount");
    }

    //==================== NEGATIVE SCENARIO: transfer above available balance ====================

    @Then("User should see the over-available transfer was rejected")
    public void userShouldSeeTheOverAvailableTransferWasRejected(){
        boolean transferCompleted = transferFundsPage.isTransferCompleteVisible();
        String outcome = transferCompleted
            ? transferFundsPage.getTransferConfirmationMessage()
            : "No transfer completion was shown.";
        Assert.assertFalse(transferCompleted,
            "Expected the over-available transfer to be rejected, but ParaBank displayed: "+outcome);
    }
}
