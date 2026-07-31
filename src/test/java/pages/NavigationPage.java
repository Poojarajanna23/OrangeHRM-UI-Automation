package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class NavigationPage {

    private final WebDriver driver;

    private final By dashboardMenu =
            By.xpath("//span[normalize-space()='Dashboard']");

    private final By adminMenu =
            By.xpath("//span[normalize-space()='Admin']");

    private final By pimMenu =
            By.xpath("//span[normalize-space()='PIM']");

    private final By leaveMenu =
            By.xpath("//span[normalize-space()='Leave']");

    private final By timeMenu =
            By.xpath("//span[normalize-space()='Time']");

    private final By recruitmentMenu =
            By.xpath("//span[normalize-space()='Recruitment']");

    private final By myInfoMenu =
            By.xpath("//span[normalize-space()='My Info']");

    private final By performanceMenu =
            By.xpath("//span[normalize-space()='Performance']");

    private final By directoryMenu =
            By.xpath("//span[normalize-space()='Directory']");

    private final By maintenanceMenu =
            By.xpath("//span[normalize-space()='Maintenance']");

    private final By claimMenu =
            By.xpath("//span[normalize-space()='Claim']");

    private final By buzzMenu =
            By.xpath("//span[normalize-space()='Buzz']");

    private final By addEmployeeTab =
            By.xpath("//a[normalize-space()='Add Employee']");

    private final By employeeListTab =
            By.xpath("//a[normalize-space()='Employee List']");

    private final By reportsTab =
            By.xpath("//a[normalize-space()='Reports']");

    private final By sidePanelToggle =
            By.cssSelector(
                    "button.oxd-main-menu-button"
            );

    public NavigationPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToDashboard() {
        clickMenu(dashboardMenu);
        WaitUtils.waitForUrlContains("/dashboard");
    }

    public void navigateToAdmin() {
        clickMenu(adminMenu);
        WaitUtils.waitForUrlContains("/admin");
    }

    public void navigateToPim() {
        clickMenu(pimMenu);
        WaitUtils.waitForUrlContains("/pim");
    }

    public void navigateToLeave() {
        clickMenu(leaveMenu);
        WaitUtils.waitForUrlContains("/leave");
    }

    public void navigateToTime() {
        clickMenu(timeMenu);
        WaitUtils.waitForUrlContains("/time");
    }

    public void navigateToRecruitment() {
        clickMenu(recruitmentMenu);
        WaitUtils.waitForUrlContains("/recruitment");
    }

    public void navigateToMyInfo() {
        clickMenu(myInfoMenu);
        WaitUtils.waitForUrlContains("/viewPersonalDetails");
    }

    public void navigateToPerformance() {
        clickMenu(performanceMenu);
        WaitUtils.waitForUrlContains("/performance");
    }

    public void navigateToDirectory() {
        clickMenu(directoryMenu);
        WaitUtils.waitForUrlContains("/directory");
    }

    public void navigateToMaintenance() {
        clickMenu(maintenanceMenu);
    }

    public void navigateToClaim() {
        clickMenu(claimMenu);
        WaitUtils.waitForUrlContains("/claim");
    }

    public void navigateToBuzz() {
        clickMenu(buzzMenu);
        WaitUtils.waitForUrlContains("/buzz");
    }

    public void navigateToAddEmployee() {
        navigateToPim();

        WaitUtils.waitForClickability(addEmployeeTab)
                .click();

        WaitUtils.waitForUrlContains("/addEmployee");
    }

    public void navigateToEmployeeList() {
        navigateToPim();

        WaitUtils.waitForClickability(employeeListTab)
                .click();

        WaitUtils.waitForUrlContains("/viewEmployeeList");
    }

    public void navigateToReports() {
        navigateToPim();

        WaitUtils.waitForClickability(reportsTab)
                .click();

        WaitUtils.waitForUrlContains("/viewDefinedPredefinedReports");
    }

    public void toggleSidePanel() {
        WaitUtils.waitForClickability(sidePanelToggle)
                .click();
    }

    private void clickMenu(By menuLocator) {
        WaitUtils.waitForClickability(menuLocator)
                .click();
    }
}