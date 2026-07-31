package hooks;

import factory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import utils.ConfigReader;

import java.io.ByteArrayInputStream;

public class Hooks {

    @Before(order = 0)
    public void setUp(
            Scenario scenario
    ) {
        try {
            System.out.println(
                    "Starting scenario: "
                            + scenario.getName()
            );

            System.out.println(
                    "Execution environment: "
                            + ConfigReader
                            .getExecutionEnvironment()
            );

            System.out.println(
                    "Browser: "
                            + ConfigReader.getBrowser()
            );

            DriverFactory.initializeDriver(
                    scenario.getName()
            );

            DriverFactory
                    .getDriver()
                    .get(ConfigReader.getBaseUrl());

        } catch (RuntimeException exception) {
            System.err.println(
                    "Failed to initialize scenario: "
                            + scenario.getName()
            );

            DriverFactory.quitDriver();

            throw exception;
        }
    }

    @After(order = 0)
    public void tearDown(
            Scenario scenario
    ) {
        if (!DriverFactory.isDriverInitialized()) {
            System.out.println(
                    "Driver was not initialized for scenario: "
                            + scenario.getName()
            );

            return;
        }

        WebDriver driver = DriverFactory.getDriver();

        try {
            if (scenario.isFailed()) {
                attachFailureScreenshot(
                        driver,
                        scenario
                );
            }

            updateSauceResult(
                    driver,
                    scenario
            );

        } catch (RuntimeException exception) {
            System.err.println(
                    "Cleanup failed for scenario "
                            + scenario.getName()
                            + ": "
                            + exception.getMessage()
            );
        } finally {
            DriverFactory.quitDriver();

            System.out.println(
                    "Finished scenario: "
                            + scenario.getName()
            );
        }
    }

    private void attachFailureScreenshot(
            WebDriver driver,
            Scenario scenario
    ) {
        if (!(driver instanceof TakesScreenshot)) {
            System.out.println(
                    "Current driver does not support screenshots."
            );

            return;
        }

        try {
            byte[] screenshot =
                    ((TakesScreenshot) driver)
                            .getScreenshotAs(OutputType.BYTES);

            String attachmentName =
                    scenario.getName()
                            + " - Failure Screenshot";

            scenario.attach(
                    screenshot,
                    "image/png",
                    attachmentName
            );

            Allure.addAttachment(
                    attachmentName,
                    "image/png",
                    new ByteArrayInputStream(screenshot),
                    ".png"
            );

        } catch (RuntimeException exception) {
            System.err.println(
                    "Unable to capture screenshot: "
                            + exception.getMessage()
            );
        }
    }

    private void updateSauceResult(
            WebDriver driver,
            Scenario scenario
    ) {
        if (!ConfigReader.isSauceExecution()) {
            return;
        }

        if (!(driver instanceof JavascriptExecutor)) {
            System.out.println(
                    "Sauce result could not be updated because "
                            + "the driver does not support JavaScript."
            );

            return;
        }

        String result =
                scenario.isFailed()
                        ? "failed"
                        : "passed";

        try {
            ((JavascriptExecutor) driver)
                    .executeScript(
                            "sauce:job-result=" + result
                    );

            System.out.println(
                    "Sauce Labs job marked as: "
                            + result
            );

        } catch (RuntimeException exception) {
            System.err.println(
                    "Unable to update Sauce Labs status: "
                            + exception.getMessage()
            );
        }
    }
}