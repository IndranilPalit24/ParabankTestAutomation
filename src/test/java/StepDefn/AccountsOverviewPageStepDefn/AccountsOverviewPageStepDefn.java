package StepDefn.AccountsOverviewPageStepDefn;

import Pages.AccountsOverviewPage.AccountsOverviewPage;
import io.cucumber.java.en.Then;
import org.testng.Assert;

import java.math.BigDecimal;
import java.util.List;
import java.util.regex.Pattern;

public class AccountsOverviewPageStepDefn {
    private static final String ACCOUNTS_OVERVIEW_HEADING = "Accounts Overview";
    private static final String ACCOUNT_COLUMN_HEADER = "Account";
    private static final String BALANCE_COLUMN_HEADER = "Balance*";
    private static final String AVAILABLE_AMOUNT_COLUMN_HEADER = "Available Amount";
    private static final String BALANCE_NOTE = "*Balance includes deposits that may be subject to holds";
    private static final Pattern CURRENCY_FORMAT = Pattern.compile("^-?\\$\\d+(,\\d{3})*\\.\\d{2}$");

    private final AccountsOverviewPage accountsOverviewPage = new AccountsOverviewPage();

    //==================== POSITIVE SCENARIO: view accounts and balances ====================

    @Then("User should see the Accounts Overview heading")
    public void userShouldSeeTheAccountsOverviewHeading(){
        accountsOverviewPage.waitForAccountsOverviewHeading();
        Assert.assertEquals(accountsOverviewPage.getAccountsOverviewHeading(), ACCOUNTS_OVERVIEW_HEADING,
            "Accounts Overview heading did not match");
    }

    @Then("User should see the Account, Balance*, and Available Amount columns")
    public void userShouldSeeTheAccountBalanceAndAvailableAmountColumns(){
        Assert.assertEquals(accountsOverviewPage.getAccountColumnHeader(), ACCOUNT_COLUMN_HEADER,
            "Account column header did not match");
        Assert.assertEquals(accountsOverviewPage.getBalanceColumnHeader(), BALANCE_COLUMN_HEADER,
            "Balance column header did not match");
        Assert.assertEquals(accountsOverviewPage.getAvailableAmountColumnHeader(), AVAILABLE_AMOUNT_COLUMN_HEADER,
            "Available Amount column header did not match");
    }

    @Then("User should see all nonempty monetary cells in currency format")
    public void userShouldSeeAllNonemptyMonetaryCellsInCurrencyFormat(){
        List<List<String>> tableRows = accountsOverviewPage.getAccountTableRows();
        boolean foundMonetaryCell = false;

        for(int rowIndex = 0; rowIndex < tableRows.size(); rowIndex++){
            List<String> row = tableRows.get(rowIndex);
            for(int cellIndex = 1; cellIndex < row.size(); cellIndex++){
                String monetaryCell = row.get(cellIndex);
                //The Total row uses a non-breaking space for its empty Available Amount cell
                if(!monetaryCell.replace("\u00A0", "").trim().isEmpty()){
                    foundMonetaryCell = true;
                    Assert.assertTrue(CURRENCY_FORMAT.matcher(monetaryCell).matches(),
                        "Expected monetary cell at row "+rowIndex+" to use $0.00 format but was: "+monetaryCell);
                }
            }
        }

        Assert.assertTrue(foundMonetaryCell, "Expected at least one nonempty monetary cell in the account table");
    }

    @Then("User should see Total balance equal the sum of account balances")
    public void userShouldSeeTotalBalanceEqualTheSumOfAccountBalances(){
        List<List<String>> tableRows = accountsOverviewPage.getAccountTableRows();
        BigDecimal accountBalanceSum = BigDecimal.ZERO;
        BigDecimal displayedTotal = null;

        for(List<String> row : tableRows){
            if(row.size() < 2){
                continue;
            }

            if("Total".equalsIgnoreCase(row.get(0))){
                displayedTotal = parseCurrencyAmount(row.get(1));
            }else if(!row.get(0).isEmpty()){
                accountBalanceSum = accountBalanceSum.add(parseCurrencyAmount(row.get(1)));
            }
        }

        Assert.assertNotNull(displayedTotal, "Expected a Total row with a displayed balance");
        Assert.assertEquals(displayedTotal.compareTo(accountBalanceSum), 0,
            "Displayed Total balance did not equal the sum of account balances");
    }

    @Then("User should see the balance note under the table")
    public void userShouldSeeTheBalanceNoteUnderTheTable(){
        Assert.assertEquals(accountsOverviewPage.getBalanceNote(), BALANCE_NOTE,
            "Balance note under the table did not match");
    }

    private BigDecimal parseCurrencyAmount(String amount){
        return new BigDecimal(amount.replace("$", "").replace(",", "").trim());
    }
}
