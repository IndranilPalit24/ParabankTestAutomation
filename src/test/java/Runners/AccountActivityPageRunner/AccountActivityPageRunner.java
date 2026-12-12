package Runners.AccountActivityPageRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "./src/test/resources/features/account-activity.feature",
        glue = {"Hooks", "StepDefn.AccountActivityPageStepDefn",
                "StepDefn.OpenAccountPageStepDefn", "StepDefn.CommonSteps"}
)
public class AccountActivityPageRunner extends AbstractTestNGCucumberTests {
}
