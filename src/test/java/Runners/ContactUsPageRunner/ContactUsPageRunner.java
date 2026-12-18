package Runners.ContactUsPageRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "./src/test/resources/features/contact-us.feature",
        glue = {"Hooks", "StepDefn.ContactUsPageStepDefn", "StepDefn.CommonSteps"}
)
public class ContactUsPageRunner extends AbstractTestNGCucumberTests {
}
