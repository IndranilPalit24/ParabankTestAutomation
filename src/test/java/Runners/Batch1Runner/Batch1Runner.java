package Runners.Batch1Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "./src/test/resources/features",
        glue = {"Hooks", "StepDefn"},
        tags = "@testng1"
)
public class Batch1Runner extends AbstractTestNGCucumberTests {
}
