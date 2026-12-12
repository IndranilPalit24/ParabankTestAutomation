package Pages.FindTransactionsPage;

import DriverManager.PlaywrightManager;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.util.ArrayList;
import java.util.List;

public class FindTransactionsPage {
    private final Page page = PlaywrightManager.getPage();
    //Find Transactions controls have no accessible labels, using their observed stable IDs
    private final Locator accountDropdown = page.locator("#accountId");
    private final Locator transactionIdField = page.locator("#transactionId");
    private final Locator findByIdButton = page.locator("#findById");
    private final Locator transactionIdError = page.locator("#transactionIdError");
    private final Locator transactionDateField = page.locator("#transactionDate");
    private final Locator findByDateButton = page.locator("#findByDate");
    private final Locator transactionDateError = page.locator("#transactionDateError");
    private final Locator amountField = page.locator("#amount");
    private final Locator findByAmountButton = page.locator("#findByAmount");
    private final Locator transactionResultsHeading = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Transaction Results"));
    //Results table has no accessible name; using its observed stable ID
    private final Locator transactionTable = page.locator("#transactionTable");
    private final Locator transactionResultRows = page.locator("#transactionTable tbody tr");

    public void waitForFindTransactionsPage(){
        page.waitForURL("**/findtrans.htm");
    }

    public void selectAccount(String accountId){
        accountDropdown.selectOption(accountId);
    }

    public void enterAmount(String amount){
        amountField.fill(amount);
    }

    public void clickFindByAmount(){
        //Submit button: wait until visible before clicking
        findByAmountButton.waitFor();
        findByAmountButton.click();
    }

    public void leaveTransactionIdEmpty(){
        transactionIdField.fill("");
    }

    public void clickFindById(){
        //Submit button: wait until visible before clicking
        findByIdButton.waitFor();
        findByIdButton.click();
    }

    public void enterDate(String date){
        transactionDateField.fill(date);
    }

    public void clickFindByDate(){
        //Submit button: wait until visible before clicking
        findByDateButton.waitFor();
        findByDateButton.click();
    }

    public void waitForTransactionResults(){
        transactionResultsHeading.waitFor();
        transactionTable.waitFor();
        transactionResultRows.first().waitFor();
    }

    public String getTransactionResultsHeading(){
        transactionResultsHeading.waitFor();
        return transactionResultsHeading.textContent().trim();
    }

    public List<List<String>> getTransactionResultRows(){
        transactionTable.waitFor();
        transactionResultRows.first().waitFor();
        List<List<String>> resultRows = new ArrayList<>();

        for(Locator row : transactionResultRows.all()){
            List<String> rowValues = new ArrayList<>();
            for(String cellText : row.locator("td").allTextContents()){
                rowValues.add(cellText.trim());
            }
            resultRows.add(rowValues);
        }

        return resultRows;
    }

    public void waitForTransactionIdError(){
        transactionIdError.waitFor();
    }

    public String getTransactionIdError(){
        transactionIdError.waitFor();
        return transactionIdError.textContent().trim();
    }

    public void waitForTransactionDateError(){
        transactionDateError.waitFor();
    }

    public String getTransactionDateError(){
        transactionDateError.waitFor();
        return transactionDateError.textContent().trim();
    }
}
