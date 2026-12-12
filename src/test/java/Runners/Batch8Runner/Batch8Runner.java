package Runners.Batch8Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "./src/test/resources/features",
        glue = {"Hooks", "StepDefn"},
        tags = "@testng8"
)
public class Batch8Runner extends AbstractTestNGCucumberTests {
}
