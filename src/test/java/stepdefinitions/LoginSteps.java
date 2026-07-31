package stepdefinitions;

import factory.DriverFactory;
import io.cucumber.java.en.When;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginSteps {

    private LoginPage loginPage;

    @When("the user logs in with valid credentials")
    public void loginWithValidCredentials() {

        loginPage = new LoginPage(
                DriverFactory.getDriver()
        );

        loginPage.login(
                ConfigReader.getOrangeHrmUsername(),
                ConfigReader.getOrangeHrmPassword()
        );
    }
}