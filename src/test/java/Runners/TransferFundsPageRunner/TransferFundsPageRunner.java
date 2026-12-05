package Runners.TransferFundsPageRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "./src/test/resources/features/transfer-funds.feature",
        glue = {"Hooks", "StepDefn.TransferFundsPageStepDefn", "StepDefn.CommonSteps"}
)
public class TransferFundsPageRunner extends AbstractTestNGCucumberTests {
}
