package com.demowebshop.runner;


import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = {
                "src/test/resources/features/placeOrder.feature",
                "src/test/resources/features/placeAPI.feature"},
        glue = {"com.demowebshop.steps"},
        plugin = {"pretty",
                "html:target/cucumber-reports.html",
                "json:target/cucumber-reports/Cucumber.json",
        }
        
)
public class TestRunner {
}
