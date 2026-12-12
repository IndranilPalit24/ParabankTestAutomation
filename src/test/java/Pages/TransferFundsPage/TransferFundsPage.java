package Pages.TransferFundsPage;

import DriverManager.PlaywrightManager;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.math.BigDecimal;

public class TransferFundsPage {
    private final Page page = PlaywrightManager.getPage();
    private final Locator amountField = page.locator("#amount");
    private final Locator fromAccountDropdown = page.locator("#fromAccountId");
    private final Locator toAccountDropdown = page.locator("#toAccountId");
    private final Locator transferButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Transfer"));
    private final Locator transferCompleteHeading = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Transfer Complete!"));
    private final Locator transferConfirmationMessage = page.locator("#rightPanel p").filter(new Locator.FilterOptions().setHasText("has been transferred"));

    public void enterAmount(BigDecimal amount){
        amountField.fill(amount.toPlainString());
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
        transferButton.click();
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
