package Pages.NavigationPage;

import DriverManager.PlaywrightManager;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class NavigationPage {
    private final Page page = PlaywrightManager.getPage();

    public void waitForPageHeading(String heading){
        page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(heading)).waitFor();
    }

    public String getPageHeading(String heading){
        waitForPageHeading(heading);
        return page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName(heading))
            .textContent().trim();
    }
}
