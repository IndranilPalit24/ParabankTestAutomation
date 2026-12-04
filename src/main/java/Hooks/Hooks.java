package Hooks;

import ConfigManager.ConfigurationManager;
import DriverManager.PlaywrightManager;
import com.microsoft.playwright.Tracing;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import java.nio.file.Paths;

public class Hooks {

    @Before
    public void setUp(){
        PlaywrightManager
                .initBrowser(ConfigurationManager.getBrowser(),
                        ConfigurationManager.getHeadless());
        if(ConfigurationManager.getTrace()){
            //Records a screenshot and DOM snapshot of every action, viewable after the run
            PlaywrightManager.getContext().tracing().start(new Tracing.StartOptions()
                    .setScreenshots(true)
                    .setSnapshots(true));
        }
    }

    @After
    public void tearDown(Scenario scenario){
        //Trace must be saved before the browser closes
        if(ConfigurationManager.getTrace() && PlaywrightManager.getContext()!=null){
            String traceName = scenario.getName().replaceAll("[^a-zA-Z0-9]", "_");
            PlaywrightManager.getContext().tracing().stop(new Tracing.StopOptions()
                    .setPath(Paths.get("traces", traceName+".zip")));
        }
        PlaywrightManager.closeBrowser();
    }
}
