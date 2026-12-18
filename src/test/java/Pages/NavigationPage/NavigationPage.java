package Pages.NavigationPage;

import DriverManager.PlaywrightManager;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class NavigationPage {
    private final Page page = PlaywrightManager.getPage();
    //Exact name: the footer link "Contact Us" would also match "contact"
    private final Locator contactLink = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("contact").setExact(true));

    public void clickContactLink(){
        //Submit button: wait until visible before clicking
        contactLink.waitFor();
        contactLink.click();
    }

    public void waitForPageHeading(String heading){
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(heading)).waitFor();
    }

    public String getPageHeading(String heading){
        waitForPageHeading(heading);
        return page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(heading))
            .textContent().trim();
    }
}
