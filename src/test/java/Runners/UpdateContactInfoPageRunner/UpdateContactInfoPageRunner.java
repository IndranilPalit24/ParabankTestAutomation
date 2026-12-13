package Runners.UpdateContactInfoPageRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "./src/test/resources/features/update-contact-info.feature",
        glue = {"Hooks", "StepDefn.UpdateContactInfoPageStepDefn", "StepDefn.NavigationPageStepDefn", "StepDefn.CommonSteps"}


)
public class UpdateContactInfoPageRunner extends AbstractTestNGCucumberTests {
}
