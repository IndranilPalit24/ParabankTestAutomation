package Runners.FindTransactionsPageRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "./src/test/resources/features/find-transactions.feature",
        glue = {"Hooks", "StepDefn.FindTransactionsPageStepDefn", "StepDefn.CommonSteps", "StepDefn.TransferFundsPageStepDefn"}


)
public class FindTransactionsPageRunner extends AbstractTestNGCucumberTests {
}
