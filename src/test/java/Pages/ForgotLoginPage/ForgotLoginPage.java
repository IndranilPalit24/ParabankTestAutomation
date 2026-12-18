package Pages.ForgotLoginPage;

import DriverManager.PlaywrightManager;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.util.ArrayList;
import java.util.List;

public class ForgotLoginPage {
    private final Page page = PlaywrightManager.getPage();
    private final Locator findMyLoginInfoButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Find My Login Info"));
    //Field errors have no role or label, using the error class scoped to the right panel
    private final Locator fieldErrorMessages = page.locator("#rightPanel span.error");

    public void waitForForgotLoginPage(){
        page.waitForURL("**/lookup.htm*");
    }

    public void clickFindMyLoginInfo(){
        //Submit button: wait until visible before clicking
        findMyLoginInfoButton.waitFor();
        findMyLoginInfoButton.click();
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
