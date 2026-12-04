package Runners.LoginPageRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "./src/test/resources/features/login.feature",
        glue = {"Hooks", "StepDefn.LoginPageStepDefn","StepDefn.CommonSteps"}
        

)
public class LoginPageRunner extends AbstractTestNGCucumberTests {
}
