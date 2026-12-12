package Pages.OpenAccountPage;

import DriverManager.PlaywrightManager;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.SelectOption;

public class OpenAccountPage {
    private final Page page = PlaywrightManager.getPage();
    //No accessible name on the account type dropdown, using its stable id
    private final Locator accountTypeDropdown = page.locator("#type");
    //No accessible name on the funding account dropdown, using its stable id
    private final Locator fundingAccountDropdown = page.locator("#fromAccountId");
    private final Locator openNewAccountButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Open New Account"));
    //Confirmation is a heading, using its observed accessible role and name
    private final Locator accountOpenedHeading = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Account Opened!"));
    //Static confirmation text has no label or placeholder
    private final Locator accountOpenedMessage = page.getByText("Congratulations, your account is now open.");
    //Dynamic account number link has no stable accessible name, scoped to its confirmation text
    private final Locator newAccountNumberParagraph = page.locator("#rightPanel p").filter(new Locator.FilterOptions().setHasText("Your new account number:"));
    private final Locator newAccountNumberLink = newAccountNumberParagraph.getByRole(AriaRole.LINK);

    public void waitForOpenNewAccountPage(){
        page.waitForURL("**/openaccount.htm");
    }

    public void selectAccountType(String accountType){
        accountTypeDropdown.selectOption(new SelectOption().setLabel(accountType));
    }

    public void selectFundingAccount(String accountId){
        fundingAccountDropdown.selectOption(accountId);
    }

    public void clickOpenNewAccount(){
        //Submit button: wait until visible before clicking
        openNewAccountButton.waitFor();
        openNewAccountButton.click();
    }

    public void waitForAccountOpened(){
        accountOpenedHeading.waitFor();
    }

    public String getAccountOpenedHeading(){
        accountOpenedHeading.waitFor();
        return accountOpenedHeading.textContent().trim();
    }

    public String getAccountOpenedMessage(){
        accountOpenedMessage.waitFor();
        return accountOpenedMessage.textContent().trim();
    }

    public String getNewAccountNumberParagraph(){
        newAccountNumberParagraph.waitFor();
        return newAccountNumberParagraph.textContent().trim();
    }

    public String getNewAccountNumber(){
        newAccountNumberLink.waitFor();
        return newAccountNumberLink.textContent().trim();
    }

    public void clickNewAccountNumberLink(){
        //Navigation link: wait until visible before clicking
        newAccountNumberLink.waitFor();
        newAccountNumberLink.click();
    }

    public void waitForAccountActivityPage(){
        page.waitForURL("**/activity.htm*");
    }
}
