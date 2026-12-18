package Pages.ContactUsPage;

import DriverManager.PlaywrightManager;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.util.ArrayList;
import java.util.List;

public class ContactUsPage {
    private final Page page = PlaywrightManager.getPage();
    private final Locator sendToCustomerCareButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Send to Customer Care"));
    //Field errors have no role or label, using the error class scoped to the right panel
    private final Locator fieldErrorMessages = page.locator("#rightPanel span.error");

    public void waitForContactUsPage(){
        page.waitForURL("**/contact.htm*");
    }

    public void clickSendToCustomerCare(){
        //Submit button: wait until visible before clicking
        sendToCustomerCareButton.waitFor();
        sendToCustomerCareButton.click();
    }

    public List<String> getFieldErrorMessages(){
        fieldErrorMessages.first().waitFor();
        List<String> errorMessages = new ArrayList<>();
        for(String errorText : fieldErrorMessages.allTextContents()){
            errorMessages.add(errorText.trim());
        }
        return errorMessages;
    }
}
