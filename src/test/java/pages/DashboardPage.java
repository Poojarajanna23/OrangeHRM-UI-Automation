package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class DashboardPage {

    private static final Logger LOGGER =
            LogManager.getLogger(
                    DashboardPage.class
            );

    private final WaitUtils waitUtils;

    private final By dashboardHeading =
            By.xpath(
                    "//h6[normalize-space()='Dashboard']"
            );

    private final By userMenu =
            By.cssSelector(
                    ".oxd-userdropdown-name"
            );

    public DashboardPage(WebDriver driver) {
        this.waitUtils = new WaitUtils(driver);
    }

    public boolean isDashboardDisplayed() {

        LOGGER.info(
                "Verifying Dashboard page"
        );

        return waitUtils
                .waitForVisibility(
                        dashboardHeading
                )
                .isDisplayed();
    }

    public void openUserMenu() {

        waitUtils
                .waitForClickability(userMenu)
                .click();
    }
}