package Runners.Batch9Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "./src/test/resources/features",
        glue = {"Hooks", "StepDefn"},
        tags = "@testng9"
)
public class Batch9Runner extends AbstractTestNGCucumberTests {
}
