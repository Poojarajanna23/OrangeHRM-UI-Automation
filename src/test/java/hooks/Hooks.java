package hooks;

import factory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import utils.ConfigReader;

import java.io.ByteArrayInputStream;

public class Hooks {

    private static final Logger LOGGER =
            LogManager.getLogger(Hooks.class);

    @Before
    public void beforeScenario(
            Scenario scenario) {

        LOGGER.info(
                "Starting scenario: {}",
                scenario.getName()
        );

        DriverFactory.createDriver();

        Allure.addAttachment(
                "Environment",
                ConfigReader.get("environment")
        );

        Allure.addAttachment(
                "Browser",
                ConfigReader.get("browser")
        );
    }

    @After
    public void afterScenario(
            Scenario scenario) {

        try {

            if (scenario.isFailed()) {

                LOGGER.error(
                        "Scenario failed: {}",
                        scenario.getName()
                );

                byte[] screenshot =
                        ((TakesScreenshot)
                                DriverFactory.getDriver())
                                .getScreenshotAs(
                                        OutputType.BYTES
                                );

                scenario.attach(
                        screenshot,
                        "image/png",
                        "Failure screenshot"
                );

                Allure.addAttachment(
                        "Failure screenshot",
                        new ByteArrayInputStream(
                                screenshot
                        )
                );

            } else {

                LOGGER.info(
                        "Scenario passed: {}",
                        scenario.getName()
                );
            }

        } finally {

            DriverFactory.quitDriver();
        }
    }
}