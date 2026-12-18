package Pages.RequestLoanPage;

import DriverManager.PlaywrightManager;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.SelectOption;

public class RequestLoanPage {
    private final Page page = PlaywrightManager.getPage();
    //Loan form fields have no accessible labels, so use their stable IDs
    private final Locator loanAmountField = page.locator("#amount");
    private final Locator downPaymentField = page.locator("#downPayment");
    private final Locator fromAccountDropdown = page.locator("#fromAccountId");
    private final Locator applyNowButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Apply Now"));
    private final Locator loanRequestProcessedHeading = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Loan Request Processed"));
    private final Locator emptyLoanErrorHeading = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Error!"));
    private final Locator loanOutcomeHeading = loanRequestProcessedHeading.or(emptyLoanErrorHeading);
    //Result table is the only element with role table (the loan form table is layout only)
    private final Locator loanResultTable = page.getByRole(AriaRole.TABLE);
    //Approval message is static text on the result page
    private final Locator approvalMessage = page.getByText("Congratulations, your loan has been approved.");
    //Result messages have no role or label, so locate their exact visible text
    private final Locator denialMessage = page.getByText("We cannot grant a loan in that amount with your available funds.");
    private final Locator emptyLoanErrorMessage = page.getByText("An internal error has occurred and has been logged.");
    //The account link has a dynamic name, so locate it through its confirmation paragraph
    private final Locator newLoanAccountNumberParagraph = page.locator("#rightPanel p").filter(new Locator.FilterOptions().setHasText("Your new account number:"));
    private final Locator newLoanAccountNumberLink = newLoanAccountNumberParagraph.getByRole(AriaRole.LINK);

    public void enterLoanAmount(int loanAmount){
        loanAmountField.fill(String.valueOf(loanAmount));
    }

    public void enterDownPayment(int downPayment){
        downPaymentField.fill(String.valueOf(downPayment));
    }

    public void selectFirstFundingAccount(){
        fromAccountDropdown.selectOption(new SelectOption().setIndex(0));
    }

    public void clickApplyNow(){
        //Submit button: wait until visible before clicking
        applyNowButton.waitFor();
        applyNowButton.click();
        waitForLoanOutcome();
    }

    public void clearLoanAmountAndDownPayment(){
        loanAmountField.fill("");
        downPaymentField.fill("");
    }

    public void submitEmptyLoanRequest(){
        clearLoanAmountAndDownPayment();
        //Submit button: wait until visible before clicking
        applyNowButton.waitFor();
        applyNowButton.click();
        waitForEmptyLoanError();
    }

    public void waitForLoanOutcome(){
        loanOutcomeHeading.waitFor();
    }

    public void waitForEmptyLoanError(){
        emptyLoanErrorHeading.waitFor();
        emptyLoanErrorMessage.waitFor();
    }

    public String getLoanOutcomeHeading(){
        waitForLoanOutcome();
        if(emptyLoanErrorHeading.isVisible()){
            return emptyLoanErrorHeading.textContent().trim();
        }
        return loanRequestProcessedHeading.textContent().trim();
    }

    public String getLoanOutcomeErrorMessage(){
        emptyLoanErrorMessage.waitFor();
        return emptyLoanErrorMessage.textContent().trim();
    }

    public String getLoanProvider(){
        return getLoanResultValue("Loan Provider");
    }

    public String getLoanStatus(){
        return getLoanResultValue("Status");
    }

    public String getApprovalMessage(){
        approvalMessage.waitFor();
        return approvalMessage.textContent().trim();
    }

    public String getDenialMessage(){
        denialMessage.waitFor();
        return denialMessage.textContent().trim();
    }

    public String getEmptyLoanErrorHeading(){
        emptyLoanErrorHeading.waitFor();
        return emptyLoanErrorHeading.textContent().trim();
    }

    public String getEmptyLoanErrorMessage(){
        emptyLoanErrorMessage.waitFor();
        return emptyLoanErrorMessage.textContent().trim();
    }

    public String getLoanAmountValidationFeedback(){
        if(!loanAmountField.isVisible()){
            return "";
        }
        //ParaBank exposes no field feedback element; read the input's native validation message
        return (String) loanAmountField.evaluate("element => element.validationMessage");
    }

    public String getDownPaymentValidationFeedback(){
        if(!downPaymentField.isVisible()){
            return "";
        }
        //ParaBank exposes no field feedback element; read the input's native validation message
        return (String) downPaymentField.evaluate("element => element.validationMessage");
    }

    public boolean isLoanRequestProcessedVisible(){
        return loanRequestProcessedHeading.isVisible();
    }

    public String getNewLoanAccountNumber(){
        newLoanAccountNumberLink.waitFor();
        return newLoanAccountNumberLink.textContent().trim();
    }

    public String getNewLoanAccountNumberConfirmation(){
        newLoanAccountNumberParagraph.waitFor();
        return newLoanAccountNumberParagraph.textContent().trim();
    }

    private String getLoanResultValue(String rowLabel){
        loanResultTable.waitFor();
        String label = rowLabel+":";

        for(String rowText : loanResultTable.locator("tr").allTextContents()){
            String trimmedRowText = rowText.trim();
            if(trimmedRowText.startsWith(label)){
                return trimmedRowText.substring(label.length()).trim();
            }
        }

        return "";
    }
}
