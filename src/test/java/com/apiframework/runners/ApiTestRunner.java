package com.apiframework.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * Cucumber Test Runner for API Tests
 * Configures Cucumber options, glue path, report generation
 */
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.apiframework.stepdefinitions",
        tags = "@api or @regression",
        plugin = {
                "pretty",
                "html:target/reports/cucumber-report.html",
                "json:target/reports/cucumber-report.json",
                "junit:target/reports/cucumber-report.xml"
        },
        monochrome = true,
        dryRun = false,
        publish = false
)
public class ApiTestRunner extends AbstractTestNGCucumberTests {
    
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
