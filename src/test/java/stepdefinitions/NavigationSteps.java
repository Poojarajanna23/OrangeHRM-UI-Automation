package stepdefinitions;

import factory.DriverFactory;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import pages.AddEmployeePage;
import pages.NavigationPage;

public class NavigationSteps {

    private NavigationPage navigationPage;
    private AddEmployeePage addEmployeePage;

    private void initializePages() {

        if (navigationPage == null) {
            navigationPage = new NavigationPage(
                    DriverFactory.getDriver()
            );
        }

        if (addEmployeePage == null) {
            addEmployeePage = new AddEmployeePage(
                    DriverFactory.getDriver()
            );
        }
    }

    @When("the user navigates to PIM")
    public void theUserNavigatesToPim() {

        initializePages();

        navigationPage.navigateToPim();
    }

    @When("the user navigates to Add Employee")
    public void theUserNavigatesToAddEmployee() {

        initializePages();

        navigationPage.navigateToAddEmployee();
    }

    @When("the user navigates to Employee List")
    public void theUserNavigatesToEmployeeList() {

        initializePages();

        navigationPage.navigateToEmployeeList();
    }

    @When("the user navigates to Dashboard")
    public void theUserNavigatesToDashboard() {

        initializePages();

        navigationPage.navigateToDashboard();
    }

    @Then("the Add Employee page should be displayed")
    public void theAddEmployeePageShouldBeDisplayed() {

        initializePages();

        Assertions.assertTrue(
                addEmployeePage.isAddEmployeePageDisplayed(),
                "Add Employee page is not displayed."
        );
    }
}