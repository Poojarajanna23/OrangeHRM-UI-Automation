package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(

        features = "classpath:features",

        glue = {
                "stepdefinitions",
                "hooks"
        },

        plugin = {
                "pretty",

                "html:target/cucumber-report/cucumber.html",

                "json:target/cucumber-report/cucumber.json",

                "junit:target/cucumber-report/cucumber.xml",

                "rerun:target/failed-scenarios.txt",

                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        },

        monochrome = true,

        publish = false
)
public class TestRunner {
}