package Pages.AccountsOverviewPage;

import DriverManager.PlaywrightManager;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;

import java.util.ArrayList;
import java.util.List;

public class AccountsOverviewPage {
    private final Page page = PlaywrightManager.getPage();
    private final Locator accountsOverviewLink = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Accounts Overview"));
    //Shared menu link, using its observed accessible role and name
    private final Locator requestLoanLink = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Request Loan"));
    //Shared menu link, using its observed accessible role and name
    private final Locator openNewAccountLink = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Open New Account"));
    private final Locator transferFundsLink = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Transfer Funds"));
    //Shared menu link, using its observed accessible role and name
    private final Locator findTransactionsLink = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Find Transactions"));
    //Shared menu link, using its observed accessible role and name
    private final Locator billPayLink = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Bill Pay"));
    //Shared menu link, using its observed accessible role and name
    private final Locator updateContactInfoLink = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Update Contact Info"));
    private final Locator logOutLink = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Log Out"));
    private final Locator accountServicesHeading = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Account Services"));
    private final Locator welcomeText = page.getByText("Welcome");
    private final Locator accountsOverviewHeading = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Accounts Overview"));
    private final Locator accountTable = page.locator("#accountTable");
    private final Locator accountColumnHeader = page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Account"));
    private final Locator balanceColumnHeader = page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Balance*"));
    private final Locator availableAmountColumnHeader = page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Available Amount"));
    private final Locator accountTableRows = page.locator("#accountTable tbody tr");
    private final Locator balanceNote = page.getByText("*Balance includes deposits that may be subject to holds");

    public void clickAccountsOverviewLink(){
        //Submit button: wait until visible before clicking
        accountsOverviewLink.waitFor();
        accountsOverviewLink.click();
    }

    public void clickRequestLoanLink(){
        //Submit button: wait until visible before clicking
        requestLoanLink.waitFor();
        requestLoanLink.click();
        waitForRequestLoanPage();
    }

    public void clickOpenNewAccountLink(){
        //Submit button: wait until visible before clicking
        openNewAccountLink.waitFor();
        openNewAccountLink.click();
    }

    public void waitForAccountsOverviewPage(){
        page.waitForURL("**/overview.htm");
    }

    public void waitForRequestLoanPage(){
        page.waitForURL("**/requestloan.htm");
    }

    public void waitForAccountsOverviewHeading(){
        accountsOverviewHeading.waitFor();
    }

    public String getAccountsOverviewHeading(){
        accountsOverviewHeading.waitFor();
        return accountsOverviewHeading.textContent().trim();
    }

    public String getAccountColumnHeader(){
        accountColumnHeader.waitFor();
        return accountColumnHeader.textContent().trim();
    }

    public String getBalanceColumnHeader(){
        balanceColumnHeader.waitFor();
        return balanceColumnHeader.textContent().trim();
    }

    public String getAvailableAmountColumnHeader(){
        availableAmountColumnHeader.waitFor();
        return availableAmountColumnHeader.textContent().trim();
    }

    public List<List<String>> getAccountTableRows(){
        accountTable.waitFor();
        accountTableRows.first().waitFor();
        List<List<String>> tableRows = new ArrayList<>();

        for(Locator row : accountTableRows.all()){
            List<String> rowValues = new ArrayList<>();
            for(String cellText : row.locator("td").allTextContents()){
                rowValues.add(cellText.trim());
            }
            tableRows.add(rowValues);
        }

        return tableRows;
    }

    public boolean isAccountTableVisible(){
        return accountTable.isVisible();
    }

    public String getBalanceNote(){
        balanceNote.waitFor();
        return balanceNote.textContent().trim();
    }

    public String getAccountAvailableAmount(int accountNumber){
        for(List<String> row : getAccountTableRows()){
            if(row.size()>2&&row.get(0).equals(String.valueOf(accountNumber))){
                return row.get(2);
            }
        }
        throw new IllegalStateException("Account "+accountNumber+" was not found in Accounts Overview");
    }

    public void clickAccount(int accountNumber){
        Locator accountLink = page.getByRole(AriaRole.LINK,
            new Page.GetByRoleOptions().setName(String.valueOf(accountNumber)));
        //Submit button: wait until visible before clicking
        accountLink.waitFor();
        accountLink.click();
    }

    public void waitForAccountActivityPage(){
        page.waitForURL("**/activity.htm*");
    }

    public void clickTransferFundsLink(){
        //Submit button: wait until visible before clicking
        transferFundsLink.waitFor();
        transferFundsLink.click();
    }

    public void waitForTransferFundsPage(){
        page.waitForURL("**/transfer.htm");
    }

    public void clickFindTransactionsLink(){
        //Submit button: wait until visible before clicking
        findTransactionsLink.waitFor();
        findTransactionsLink.click();
    }

    public void waitForFindTransactionsPage(){
        page.waitForURL("**/findtrans.htm");
    }

    public void clickBillPayLink(){
        //Submit button: wait until visible before clicking
        billPayLink.waitFor();
        billPayLink.click();
    }

    public void clickUpdateContactInfoLink(){
        //Submit button: wait until visible before clicking
        updateContactInfoLink.waitFor();
        updateContactInfoLink.click();
    }

    public void clickAccountServicesLink(String link){
        switch(link){
            case "Open New Account" -> {
                clickOpenNewAccountLink();
                waitForOpenNewAccountPage();
            }
            case "Accounts Overview" -> {
                clickAccountsOverviewLink();
                waitForAccountsOverviewPage();
            }
            case "Transfer Funds" -> {
                clickTransferFundsLink();
                waitForTransferFundsPage();
            }
            case "Bill Pay" -> {
                clickBillPayLink();
                waitForBillPayPage();
            }
            case "Find Transactions" -> {
                clickFindTransactionsLink();
                waitForFindTransactionsPage();
            }
            case "Update Contact Info" -> {
                clickUpdateContactInfoLink();
                waitForUpdateContactInfoPage();
            }
            case "Request Loan" -> clickRequestLoanLink();
            default -> throw new IllegalArgumentException("Unsupported Account Services link: "+link);
        }
    }

    public void waitForOpenNewAccountPage(){
        page.waitForURL("**/openaccount.htm");
    }

    public void waitForBillPayPage(){
        page.waitForURL("**/billpay.htm");
    }

    public void waitForUpdateContactInfoPage(){
        page.waitForURL("**/updateprofile.htm");
    }

    public void clickLogOut(){
        //Submit button: wait until visible before clicking
        logOutLink.waitFor();
        logOutLink.click();
    }

    public void waitForLogoutPage(){
        page.waitForURL("**/index.htm*");
    }

    public void waitForAccountServicesMenuGone(){
        accountServicesHeading.waitFor(new Locator.WaitForOptions()
            .setState(WaitForSelectorState.DETACHED));
    }

    public boolean isAccountServicesMenuVisible(){
        return accountServicesHeading.isVisible();
    }

    public void waitForWelcomeTextGone(){
        welcomeText.waitFor(new Locator.WaitForOptions()
            .setState(WaitForSelectorState.DETACHED));
    }

    public boolean isWelcomeTextVisible(){
        return welcomeText.isVisible();
    }
}
