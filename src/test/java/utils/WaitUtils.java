package utils;

import factory.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public final class WaitUtils {

    private WaitUtils() {
        // Utility class: prevent object creation.
    }

    private static WebDriverWait getWait() {
        return new WebDriverWait(
                DriverFactory.getDriver(),
                Duration.ofSeconds(
                        ConfigReader.getExplicitWaitSeconds()
                )
        );
    }

    public static WebElement waitForVisibility(
            By locator
    ) {
        return getWait().until(
                ExpectedConditions.visibilityOfElementLocated(
                        locator
                )
        );
    }

    public static WebElement waitForVisibility(
            WebElement element
    ) {
        return getWait().until(
                ExpectedConditions.visibilityOf(element)
        );
    }

    public static WebElement waitForClickability(
            By locator
    ) {
        return getWait().until(
                ExpectedConditions.elementToBeClickable(
                        locator
                )
        );
    }

    public static WebElement waitForClickability(
            WebElement element
    ) {
        return getWait().until(
                ExpectedConditions.elementToBeClickable(
                        element
                )
        );
    }

    public static boolean waitForInvisibility(
            By locator
    ) {
        return getWait().until(
                ExpectedConditions.invisibilityOfElementLocated(
                        locator
                )
        );
    }

    public static boolean waitForUrlContains(
            String partialUrl
    ) {
        return getWait().until(
                ExpectedConditions.urlContains(partialUrl)
        );
    }

    public static boolean waitForTitleContains(
            String partialTitle
    ) {
        return getWait().until(
                ExpectedConditions.titleContains(partialTitle)
        );
    }

    public static <T> T waitUntil(
            ExpectedCondition<T> condition
    ) {
        return getWait().until(condition);
    }
}