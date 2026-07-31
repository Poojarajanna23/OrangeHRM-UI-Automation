package stepdefinitions;

import factory.DriverFactory;
import utils.ConfigReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.junit.jupiter.api.Assertions;
import pages.DashboardPage;
import pages.LoginPage;

public class LoginSteps {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    private void initializePages() {

        if (loginPage == null) {
            loginPage = new LoginPage(
                    DriverFactory.getDriver()
            );
        }

        if (dashboardPage == null) {
            dashboardPage = new DashboardPage(
                    DriverFactory.getDriver()
            );
        }
    }

    @Given("the user launches the OrangeHRM application")
    public void theUserLaunchesTheOrangeHrmApplication() {

        initializePages();

        Assertions.assertTrue(
                loginPage.isLoginPageDisplayed(),
                "Login page is not displayed."
        );
    }

    @Given("the user logs in with valid credentials")
    public void theUserLogsInWithValidCredentials() {

        initializePages();

        loginPage.enterUsername(
                ConfigReader.getOrangeHrmUsername()
        );

        loginPage.enterPassword(
                ConfigReader.getOrangeHrmPassword()
        );

        loginPage.clickLogin();

        Assertions.assertTrue(
                dashboardPage.isDashboardDisplayed(),
                "Dashboard page was not displayed."
        );
    }

    @Then("the dashboard should be displayed")
    public void theDashboardShouldBeDisplayed() {

        initializePages();

        Assertions.assertTrue(
                dashboardPage.isDashboardDisplayed()
        );
    }
}