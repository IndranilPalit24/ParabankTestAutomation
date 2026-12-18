package Runners.Batch10Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "./src/test/resources/features",
        glue = {"Hooks", "StepDefn"},
        tags = "@testng10"
)
public class Batch10Runner extends AbstractTestNGCucumberTests {
}
