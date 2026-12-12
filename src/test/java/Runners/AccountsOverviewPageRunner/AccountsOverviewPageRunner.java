package Runners.AccountsOverviewPageRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "./src/test/resources/features/accounts-overview.feature",
        glue = {"Hooks", "StepDefn.AccountsOverviewPageStepDefn", "StepDefn.CommonSteps"}
)
public class AccountsOverviewPageRunner extends AbstractTestNGCucumberTests {
}
