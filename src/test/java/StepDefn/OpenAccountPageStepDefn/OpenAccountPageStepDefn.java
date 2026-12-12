package StepDefn.OpenAccountPageStepDefn;

import Pages.AccountsOverviewPage.AccountsOverviewPage;
import Pages.OpenAccountPage.OpenAccountPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.math.BigDecimal;
import java.util.List;

public class OpenAccountPageStepDefn {
    private final OpenAccountPage openAccountPage = new OpenAccountPage();
    private final AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage();
    private static final String ACCOUNT_OPENED_HEADING = "Account Opened!";
    private static final String ACCOUNT_OPENED_MESSAGE = "Congratulations, your account is now open.";
    private static final String NEW_ACCOUNT_NUMBER_PREFIX = "Your new account number:";
    private static final BigDecimal REQUIRED_DEPOSIT = new BigDecimal("100.00");
    private String fundingAccountId;
    private BigDecimal fundingBalanceBefore;
    private String confirmationHeading;
    private String confirmationMessage;
    private String confirmationParagraph;
    private String newAccountId;

    //==================== POSITIVE SCENARIO: open a new SAVINGS account ====================

    @When("User remembers an eligible funding account and its balance")
    public void userRemembersAnEligibleFundingAccountAndItsBalance(){
        List<List<String>> accountTableRows = accountsOverviewPage.getAccountTableRows();

        for(List<String> row : accountTableRows){
            if(row.size()<3){
                continue;
            }
            try{
                Integer.parseInt(row.get(0));
            }catch(NumberFormatException e){
                continue;
            }
            BigDecimal availableAmount = parseCurrencyAmount(row.get(2));
            if(availableAmount.compareTo(REQUIRED_DEPOSIT)>=0){
                fundingAccountId = row.get(0);
                fundingBalanceBefore = parseCurrencyAmount(row.get(1));
                return;
            }
        }
        throw new IllegalStateException("No account has at least $100.00 available to fund a new account");
    }

    @When("User opens \"Open New Account\" in Account Services")
    public void userOpensOpenNewAccountInAccountServices(){
        accountsOverviewPage.clickOpenNewAccountLink();
        openAccountPage.waitForOpenNewAccountPage();
    }

    @When("User selects account type {string}")
    public void userSelectsAccountType(String accountType){
        openAccountPage.selectAccountType(accountType);
    }

    @When("User selects the funding account")
    public void userSelectsTheFundingAccount(){
        openAccountPage.selectFundingAccount(fundingAccountId);
    }

    @When("User submits the Open New Account form")
    public void userSubmitsTheOpenNewAccountForm(){
        openAccountPage.clickOpenNewAccount();
    }

    @When("User captures the account opening confirmation")
    public void userCapturesTheAccountOpeningConfirmation(){
        openAccountPage.waitForAccountOpened();
        confirmationHeading = openAccountPage.getAccountOpenedHeading();
        confirmationMessage = openAccountPage.getAccountOpenedMessage();
        confirmationParagraph = openAccountPage.getNewAccountNumberParagraph();
        newAccountId = openAccountPage.getNewAccountNumber();
    }

    @Then("User should see the account opening confirmation")
    public void userShouldSeeTheAccountOpeningConfirmation(){
        accountsOverviewPage.waitForAccountsOverviewPage();
        Assert.assertEquals(confirmationHeading, ACCOUNT_OPENED_HEADING,
            "Account opened heading did not match");
        Assert.assertEquals(confirmationMessage, ACCOUNT_OPENED_MESSAGE,
            "Account opened message did not match");
        Assert.assertNotNull(newAccountId, "Expected the new account number link to be present");
        Assert.assertFalse(newAccountId.isEmpty(), "Expected the new account number link to have a number");
        Assert.assertEquals(confirmationParagraph, NEW_ACCOUNT_NUMBER_PREFIX+" "+newAccountId,
            "New account number confirmation did not contain the linked account number");
    }

    @Then("User should see the new account balance is $100.00")
    public void userShouldSeeTheNewAccountBalanceIs10000(){
        accountsOverviewPage.waitForAccountsOverviewPage();
        BigDecimal newAccountBalance = findAccountBalance(accountsOverviewPage.getAccountTableRows(), newAccountId);

        Assert.assertNotNull(newAccountBalance, "Expected the new account to appear in Accounts Overview");
        Assert.assertEquals(newAccountBalance.compareTo(REQUIRED_DEPOSIT), 0,
            "New account balance was not $100.00");
    }

    @Then("User should see the funding account balance decreased by $100.00")
    public void userShouldSeeTheFundingAccountBalanceDecreasedBy10000(){
        accountsOverviewPage.waitForAccountsOverviewPage();
        BigDecimal fundingBalanceAfter = findAccountBalance(accountsOverviewPage.getAccountTableRows(), fundingAccountId);

        Assert.assertNotNull(fundingBalanceAfter, "Expected the funding account to appear in Accounts Overview");
        Assert.assertNotNull(fundingBalanceBefore, "Expected to capture the funding account balance before opening");
        Assert.assertEquals(fundingBalanceBefore.subtract(REQUIRED_DEPOSIT).compareTo(fundingBalanceAfter), 0,
            "Funding account balance did not decrease by exactly $100.00");
    }

    private BigDecimal findAccountBalance(List<List<String>> accountTableRows, String accountId){
        if(accountId==null){
            return null;
        }

        for(List<String> row : accountTableRows){
            if(row.size()>=2&&accountId.equals(row.get(0))){
                return parseCurrencyAmount(row.get(1));
            }
        }

        return null;
    }

    private BigDecimal parseCurrencyAmount(String amount){
        return new BigDecimal(amount.replace("$", "").replace(",", "").trim());
    }
}
