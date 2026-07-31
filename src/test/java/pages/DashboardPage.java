package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class DashboardPage {

    private final WebDriver driver;

    private final By dashboardHeading =
            By.xpath("//h6[normalize-space()='Dashboard']");

    private final By userProfileDropdown =
            By.cssSelector(".oxd-userdropdown-tab");

    private final By logoutLink =
            By.xpath("//a[normalize-space()='Logout']");

    private final By timeAtWorkWidget =
            By.xpath("//p[normalize-space()='Time at Work']");

    private final By myActionsWidget =
            By.xpath("//p[normalize-space()='My Actions']");

    private final By quickLaunchWidget =
            By.xpath("//p[normalize-space()='Quick Launch']");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isDashboardDisplayed() {
        return WaitUtils.waitForVisibility(dashboardHeading)
                .isDisplayed();
    }

    public String getDashboardHeading() {
        return WaitUtils.waitForVisibility(dashboardHeading)
                .getText();
    }

    public boolean isTimeAtWorkWidgetDisplayed() {
        return WaitUtils.waitForVisibility(timeAtWorkWidget)
                .isDisplayed();
    }

    public boolean isMyActionsWidgetDisplayed() {
        return WaitUtils.waitForVisibility(myActionsWidget)
                .isDisplayed();
    }

    public boolean isQuickLaunchWidgetDisplayed() {
        return WaitUtils.waitForVisibility(quickLaunchWidget)
                .isDisplayed();
    }

    public void openUserProfileDropdown() {
        WaitUtils.waitForClickability(userProfileDropdown)
                .click();
    }

    public void clickLogout() {
        openUserProfileDropdown();

        WaitUtils.waitForClickability(logoutLink)
                .click();
    }

    public boolean isDashboardUrlDisplayed() {
        return WaitUtils.waitForUrlContains("/dashboard");
    }
}