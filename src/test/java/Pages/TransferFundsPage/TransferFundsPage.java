package Pages.TransferFundsPage;

import DriverManager.PlaywrightManager;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.math.BigDecimal;

public class TransferFundsPage {
    private final Page page = PlaywrightManager.getPage();
    //Transfer fields have no associated label, using their ids
    private final Locator amountField = page.locator("#amount");
    private final Locator fromAccountDropdown = page.locator("#fromAccountId");
    private final Locator toAccountDropdown = page.locator("#toAccountId");
    private final Locator transferButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Transfer"));
    private final Locator transferCompleteHeading = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Transfer Complete!"));
    //Confirmation paragraph has no role or label, using CSS scoped to the right panel
    private final Locator transferConfirmationMessage = page.locator("#rightPanel p").filter(new Locator.FilterOptions().setHasText("has been transferred"));

    public void enterAmount(BigDecimal amount){
        amountField.fill(amount.toPlainString());
    }

    public void enterAmountText(String amount){
        amountField.fill(amount);
    }

    public void selectFromAccount(int accountNumber){
        fromAccountDropdown.selectOption(String.valueOf(accountNumber));
    }

    public void selectToAccount(int accountNumber){
        toAccountDropdown.selectOption(String.valueOf(accountNumber));
    }

    public void clickTransfer(){
        //Submit button: wait until visible before clicking
        transferButton.waitFor();
        //Wait for the transfer request, so both completed and rejected transfers are rendered before any check
        page.waitForResponse(response -> response.url().contains("/services_proxy/bank/transfer"),
            () -> transferButton.click());
    }

    public void waitForTransferComplete(){
        transferCompleteHeading.waitFor();
    }

    public String getTransferCompleteHeading(){
        transferCompleteHeading.waitFor();
        return transferCompleteHeading.textContent().trim();
    }

    public String getTransferConfirmationMessage(){
        transferConfirmationMessage.waitFor();
        return transferConfirmationMessage.textContent().trim();
    }

    public boolean isTransferCompleteVisible(){
        return transferCompleteHeading.isVisible();
    }
}
