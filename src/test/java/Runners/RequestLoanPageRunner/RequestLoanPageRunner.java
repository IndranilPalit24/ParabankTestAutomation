package Runners.RequestLoanPageRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "./src/test/resources/features/request-loan.feature",
        glue = {"Hooks", "StepDefn.RequestLoanPageStepDefn", "StepDefn.CommonSteps"}


)
public class RequestLoanPageRunner extends AbstractTestNGCucumberTests {
}
