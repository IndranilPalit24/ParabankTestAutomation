package Runners.NavigationPageRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "./src/test/resources/features/navigation.feature",
        glue = {"Hooks", "StepDefn.NavigationPageStepDefn", "StepDefn.CommonSteps"}


)
public class NavigationPageRunner extends AbstractTestNGCucumberTests {
}
