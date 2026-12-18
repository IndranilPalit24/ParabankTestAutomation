package Runners.SessionPageRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "./src/test/resources/features/session.feature",
        glue = {"Hooks", "StepDefn.SessionPageStepDefn", "StepDefn.LoginPageStepDefn", "StepDefn.TransferFundsPageStepDefn", "StepDefn.CommonSteps"}
)
public class SessionPageRunner extends AbstractTestNGCucumberTests {
}
