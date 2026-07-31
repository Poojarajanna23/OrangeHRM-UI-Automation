package stepdefinitions;

import factory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import pages.DashboardPage;
import pages.LoginPage;
import utils.ConfigReader;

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

        Assert.assertTrue(
                "Login page is not displayed.",
                loginPage.isLoginPageDisplayed()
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

        Assert.assertTrue(
                "Dashboard was not displayed after login.",
                dashboardPage.isDashboardDisplayed()
        );
    }

    @Then("the dashboard should be displayed")
    public void theDashboardShouldBeDisplayed() {

        initializePages();

        Assert.assertTrue(
                "Dashboard was not displayed after login.",
                dashboardPage.isDashboardDisplayed()
        );
    }
}