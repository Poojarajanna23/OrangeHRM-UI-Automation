package stepdefinitions;

import factory.DriverFactory;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.NavigationPage;

public class NavigationSteps {

    private NavigationPage navigationPage;

    private void initializePage() {

        if (navigationPage == null) {

            navigationPage =
                    new NavigationPage(
                            DriverFactory.getDriver()
                    );
        }
    }

    @When("I select the {string} module")
    public void selectModule(
            String moduleName) {

        initializePage();

        navigationPage.selectModule(
                moduleName
        );
    }

    @Then("the {string} page heading should be displayed")
    public void verifyPageHeading(
            String expectedHeading) {

        initializePage();

        Assert.assertTrue(
                "Page heading was not displayed: "
                        + expectedHeading,
                navigationPage
                        .isPageHeadingDisplayed(
                                expectedHeading
                        )
        );
    }
}