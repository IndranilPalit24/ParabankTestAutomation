package Runners.Batch7Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "./src/test/resources/features",
        glue = {"Hooks", "StepDefn"},
        tags = "@testng7"
)
public class Batch7Runner extends AbstractTestNGCucumberTests {
}
