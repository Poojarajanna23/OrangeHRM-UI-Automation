package stepdefinitions;

import factory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.DashboardPage;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginSteps {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    private void initializePages() {

        if (loginPage == null) {

            loginPage =
                    new LoginPage(
                            DriverFactory.getDriver()
                    );

            dashboardPage =
                    new DashboardPage(
                            DriverFactory.getDriver()
                    );
        }
    }

    @Given("I open the OrangeHRM login page")
    public void openLoginPage() {

        initializePages();
        loginPage.open();
    }

    @Given("I am logged in to OrangeHRM")
    public void loginToOrangeHrm() {

        initializePages();

        String username =
                ConfigReader.getRequiredSecret(
                        "ORANGEHRM_USERNAME"
                );

        String password =
                ConfigReader.getRequiredSecret(
                        "ORANGEHRM_PASSWORD"
                );

        loginPage.open();
        loginPage.login(username, password);

        Assert.assertTrue(
                "Dashboard was not displayed after login",
                dashboardPage.isDashboardDisplayed()
        );
    }

    @When("I log in with valid administrator credentials")
    public void loginWithValidCredentials() {

        initializePages();

        String username =
                ConfigReader.getRequiredSecret(
                        "ORANGEHRM_USERNAME"
                );

        String password =
                ConfigReader.getRequiredSecret(
                        "ORANGEHRM_PASSWORD"
                );

        loginPage.login(username, password);
    }

    @When("I enter username {string} and password {string}")
    public void enterUsernameAndPassword(
            String username,
            String password) {

        initializePages();

        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @When("I submit the login form")
    public void submitLoginForm() {

        loginPage.clickLogin();
    }

    @Then("I should be redirected to the dashboard")
    public void verifyDashboard() {

        Assert.assertTrue(
                "Dashboard page was not displayed",
                dashboardPage.isDashboardDisplayed()
        );
    }

    @Then("I should see the login validation message {string}")
    public void verifyLoginValidationMessage(
            String expectedMessage) {

        String actualMessage =
                loginPage.getValidationMessage();

        Assert.assertEquals(
                "Unexpected login validation message",
                expectedMessage,
                actualMessage
        );
    }
}