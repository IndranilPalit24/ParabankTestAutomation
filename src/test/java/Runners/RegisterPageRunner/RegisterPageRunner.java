package Runners.RegisterPageRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "./src/test/resources/features/register.feature",
        glue = {"Hooks", "StepDefn.RegisterPageStepDefn", "StepDefn.CommonSteps"}
)
public class RegisterPageRunner extends AbstractTestNGCucumberTests {
}
