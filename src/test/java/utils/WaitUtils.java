package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {

    private final WebDriverWait wait;

    public WaitUtils(WebDriver driver) {

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(
                        ConfigReader.getInt(
                                "explicit.wait.seconds"
                        )
                )
        );
    }

    public WebElement waitForVisibility(
            By locator) {

        return wait.until(
                ExpectedConditions
                        .visibilityOfElementLocated(locator)
        );
    }

    public WebElement waitForClickability(
            By locator) {

        return wait.until(
                ExpectedConditions
                        .elementToBeClickable(locator)
        );
    }

    public boolean waitForUrlToContain(
            String value) {

        return wait.until(
                ExpectedConditions.urlContains(value)
        );
    }

    public boolean waitForText(
            By locator,
            String expectedText) {

        return wait.until(
                ExpectedConditions
                        .textToBePresentInElementLocated(
                                locator,
                                expectedText
                        )
        );
    }
}