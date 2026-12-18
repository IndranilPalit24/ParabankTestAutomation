package Runners.ForgotLoginPageRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "./src/test/resources/features/forgot-login.feature",
        glue = {"Hooks", "StepDefn.ForgotLoginPageStepDefn", "StepDefn.CommonSteps"}
)
public class ForgotLoginPageRunner extends AbstractTestNGCucumberTests {
}
