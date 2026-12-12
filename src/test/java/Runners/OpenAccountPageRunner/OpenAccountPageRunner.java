package Runners.OpenAccountPageRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "./src/test/resources/features/open-account.feature",
        glue = {"Hooks", "StepDefn.OpenAccountPageStepDefn", "StepDefn.CommonSteps"}
)
public class OpenAccountPageRunner extends AbstractTestNGCucumberTests {
}
