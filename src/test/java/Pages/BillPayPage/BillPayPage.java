package Pages.BillPayPage;

import DriverManager.PlaywrightManager;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class BillPayPage {
    private final Page page = PlaywrightManager.getPage();
    //Bill Pay fields have no accessible labels, using documented name attributes
    private final Locator payeeNameField = page.locator("input[name='payee.name']");
    private final Locator payeeStreetAddressField = page.locator("input[name='payee.address.street']");
    private final Locator payeeCityField = page.locator("input[name='payee.address.city']");
    private final Locator payeeStateField = page.locator("input[name='payee.address.state']");
    private final Locator payeeZipCodeField = page.locator("input[name='payee.address.zipCode']");
    private final Locator payeePhoneNumberField = page.locator("input[name='payee.phoneNumber']");
    private final Locator payeeAccountNumberField = page.locator("input[name='payee.accountNumber']");
    private final Locator payeeAccountVerificationNumberField = page.locator("input[name='verifyAccount']");
    private final Locator paymentAmountField = page.locator("input[name='amount']");
    private final Locator fromAccountDropdown = page.locator("select[name='fromAccountId']");
    private final Locator sendPaymentButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Send Payment"));
    private final Locator billPaymentCompleteHeading = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Bill Payment Complete"));
    private final Locator billPaymentConfirmation = page.locator("#rightPanel p").filter(new Locator.FilterOptions().setHasText("Bill Payment to"));
    private final Locator additionalSuccessMessage = page.getByText("See Account Activity for more details.");
    //Validation messages have no role or label, using the ids ParaBank gives them (only shown ones)
    private final Locator visibleValidationMessages = page.locator("[id^='validationModel-']:visible");
    private final Locator accountMismatchMessage = page.locator("[id='validationModel-verifyAccount-mismatch']");

    public void waitForBillPayPage(){
        page.waitForURL("**/billpay.htm");
    }

    public void enterPayeeName(String payeeName){
        payeeNameField.fill(payeeName);
    }

    public void enterPayeeStreetAddress(String streetAddress){
        payeeStreetAddressField.fill(streetAddress);
    }

    public void enterPayeeCity(String city){
        payeeCityField.fill(city);
    }

    public void enterPayeeState(String state){
        payeeStateField.fill(state);
    }

    public void enterPayeeZipCode(String zipCode){
        payeeZipCodeField.fill(zipCode);
    }

    public void enterPayeePhoneNumber(String phoneNumber){
        payeePhoneNumberField.fill(phoneNumber);
    }

    public void enterPayeeAccountNumber(String accountNumber){
        payeeAccountNumberField.fill(accountNumber);
    }

    public void enterPayeeAccountVerificationNumber(String accountVerificationNumber){
        payeeAccountVerificationNumberField.fill(accountVerificationNumber);
    }

    public void enterPaymentAmount(BigDecimal amount){
        paymentAmountField.fill(amount.toPlainString());
    }

    public void selectFromAccount(String accountId){
        fromAccountDropdown.selectOption(accountId);
    }

    public void clickSendPayment(){
        //Submit button: wait until visible before clicking
        sendPaymentButton.waitFor();
        sendPaymentButton.click();
    }

    public void waitForBillPaymentComplete(){
        billPaymentCompleteHeading.waitFor();
    }

    public String getBillPaymentCompleteHeading(){
        billPaymentCompleteHeading.waitFor();
        return billPaymentCompleteHeading.textContent().trim();
    }

    public String getBillPaymentConfirmation(){
        billPaymentConfirmation.waitFor();
        return billPaymentConfirmation.textContent().trim();
    }

    public List<String> getVisibleValidationMessages(){
        visibleValidationMessages.first().waitFor();
        List<String> validationMessages = new ArrayList<>();
        for(String messageText : visibleValidationMessages.allTextContents()){
            validationMessages.add(messageText.trim());
        }
        return validationMessages;
    }

    public String getAccountMismatchMessage(){
        accountMismatchMessage.waitFor();
        return accountMismatchMessage.textContent().trim();
    }

    public boolean isBillPaymentCompleteVisible(){
        return billPaymentCompleteHeading.isVisible();
    }

    public String getAdditionalSuccessMessage(){
        additionalSuccessMessage.waitFor();
        return additionalSuccessMessage.textContent().trim();
    }
}
