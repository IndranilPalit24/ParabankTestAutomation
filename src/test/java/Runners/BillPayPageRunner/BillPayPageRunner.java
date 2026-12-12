package Runners.BillPayPageRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "./src/test/resources/features/bill-pay.feature",
        glue = {"Hooks", "StepDefn.BillPayPageStepDefn", "StepDefn.CommonSteps"}
)
public class BillPayPageRunner extends AbstractTestNGCucumberTests {
}
