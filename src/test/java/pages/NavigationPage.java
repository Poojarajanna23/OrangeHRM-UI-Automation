package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class NavigationPage {

    private static final Logger LOGGER =
            LogManager.getLogger(
                    NavigationPage.class
            );

    private final WaitUtils waitUtils;

    public NavigationPage(WebDriver driver) {
        this.waitUtils = new WaitUtils(driver);
    }

    public void selectModule(
            String moduleName) {

        LOGGER.info(
                "Selecting module: {}",
                moduleName
        );

        By moduleLocator =
                By.xpath(
                        "//span[normalize-space()='"
                                + moduleName
                                + "']"
                );

        waitUtils
                .waitForClickability(moduleLocator)
                .click();
    }

    public boolean isPageHeadingDisplayed(
            String heading) {

        LOGGER.info(
                "Verifying heading: {}",
                heading
        );

        By headingLocator =
                By.xpath(
                        "//h6[normalize-space()='"
                                + heading
                                + "']"
                );

        return waitUtils
                .waitForVisibility(
                        headingLocator
                )
                .isDisplayed();
    }
}