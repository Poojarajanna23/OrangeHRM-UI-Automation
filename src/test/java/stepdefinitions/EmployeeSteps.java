package stepdefinitions;

import utils.ConfigReader;
import factory.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import pages.AddEmployeePage;
import pages.DashboardPage;
import pages.LoginPage;
import pages.NavigationPage;

public class EmployeeSteps {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private NavigationPage navigationPage;
    private AddEmployeePage addEmployeePage;

    /*
     * Initialize page objects only after the driver has been created
     * by the Cucumber @Before hook.
     */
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

    @Given("the user is logged into OrangeHRM")
    public void theUserIsLoggedIntoOrangeHrm() {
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
                "Dashboard was not displayed after login."
        );
    }

    @When("the user navigates to the Add Employee page")
    public void theUserNavigatesToTheAddEmployeePage() {
        initializePages();

        navigationPage.navigateToAddEmployee();

        Assertions.assertTrue(
                addEmployeePage.isAddEmployeePageDisplayed(),
                "Add Employee page was not displayed."
        );
    }

    @When("the user enters first name {string}")
    public void theUserEntersFirstName(String firstName) {
        initializePages();
        addEmployeePage.enterFirstName(firstName);
    }

    @And("the user enters middle name {string}")
    public void theUserEntersMiddleName(String middleName) {
        initializePages();
        addEmployeePage.enterMiddleName(middleName);
    }

    @And("the user enters last name {string}")
    public void theUserEntersLastName(String lastName) {
        initializePages();
        addEmployeePage.enterLastName(lastName);
    }

    @And("the user enters employee ID {string}")
    public void theUserEntersEmployeeId(String employeeId) {
        initializePages();
        addEmployeePage.enterEmployeeId(employeeId);
    }

    @And("the user saves the employee")
    public void theUserSavesTheEmployee() {
        initializePages();
        addEmployeePage.clickSave();
    }

    @Then("the employee should be created successfully")
    public void theEmployeeShouldBeCreatedSuccessfully() {
        initializePages();

        Assertions.assertTrue(
                addEmployeePage.isEmployeeCreatedSuccessfully(),
                "The Personal Details page was not displayed."
        );
    }

    @When(
            "the user adds an employee with first name {string} and last name {string}"
    )
    public void theUserAddsAnEmployeeWithFirstAndLastName(
            String firstName,
            String lastName
    ) {
        initializePages();

        navigationPage.navigateToAddEmployee();

        addEmployeePage.addEmployee(
                firstName,
                lastName
        );
    }

    @When(
            "the user adds an employee with first name {string}, middle name {string}, and last name {string}"
    )
    public void theUserAddsAnEmployeeWithFullName(
            String firstName,
            String middleName,
            String lastName
    ) {
        initializePages();

        navigationPage.navigateToAddEmployee();

        addEmployeePage.addEmployee(
                firstName,
                middleName,
                lastName
        );
    }
}