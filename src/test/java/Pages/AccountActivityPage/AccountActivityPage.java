package Pages.AccountActivityPage;

import DriverManager.PlaywrightManager;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.util.ArrayList;
import java.util.List;

public class AccountActivityPage {
    private final Page page = PlaywrightManager.getPage();
    private final Locator accountDetailsHeading = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Account Details"));
    //No accessible name on the account number value, using its stable id
    private final Locator accountNumber = page.locator("#accountId");
    //No accessible name on the account type value, using its stable id
    private final Locator accountType = page.locator("#accountType");
    //No accessible name on the balance value, using its stable id
    private final Locator balance = page.locator("#balance");
    //No accessible name on the available balance value, using its stable id
    private final Locator availableBalance = page.locator("#availableBalance");
    //No accessible name on the Activity Period dropdown, using its stable id
    private final Locator activityPeriodDropdown = page.locator("#month");
    //No accessible name on the transaction Type dropdown, using its stable id
    private final Locator transactionTypeDropdown = page.locator("#transactionType");
    //No accessible name on transaction rows, using the table's stable id
    private final Locator transactionRows = page.locator("#transactionTable tbody tr");

    public String getAccountDetailsHeading(){
        accountDetailsHeading.waitFor();
        return accountDetailsHeading.textContent().trim();
    }

    public String getAccountNumber(){
        accountNumber.waitFor();
        return accountNumber.textContent().trim();
    }

    public String getAccountType(){
        accountType.waitFor();
        return accountType.textContent().trim();
    }

    public String getBalance(){
        balance.waitFor();
        return balance.textContent().trim();
    }

    public String getAvailableBalance(){
        availableBalance.waitFor();
        return availableBalance.textContent().trim();
    }

    public List<String> getActivityPeriodOptions(){
        activityPeriodDropdown.waitFor();
        return getOptionLabels(activityPeriodDropdown);
    }

    public List<String> getTransactionTypeOptions(){
        transactionTypeDropdown.waitFor();
        return getOptionLabels(transactionTypeDropdown);
    }

    public List<List<String>> getTransactionRows(){
        transactionRows.waitFor();
        List<List<String>> rows = new ArrayList<>();

        for(Locator row : transactionRows.all()){
            List<String> cells = row.locator("td").allInnerTexts().stream()
                .map(String::trim)
                .toList();
            rows.add(cells);
        }

        return rows;
    }

    private List<String> getOptionLabels(Locator dropdown){
        return dropdown.locator("option").allInnerTexts().stream()
            .map(String::trim)
            .toList();
    }
}
