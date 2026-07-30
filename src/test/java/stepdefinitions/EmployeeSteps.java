package stepdefinitions;

import factory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import model.EmployeeData;
import org.junit.Assert;
import org.openqa.selenium.By;
import pages.AddEmployeePage;
import pages.NavigationPage;
import utils.TestDataFactory;
import utils.WaitUtils;

public class EmployeeSteps {

    private AddEmployeePage addEmployeePage;
    private NavigationPage navigationPage;
    private WaitUtils waitUtils;

    private EmployeeData employeeData;

    private void initializePages() {

        if (addEmployeePage == null) {

            addEmployeePage =
                    new AddEmployeePage(
                            DriverFactory.getDriver()
                    );

            navigationPage =
                    new NavigationPage(
                            DriverFactory.getDriver()
                    );

            waitUtils =
                    new WaitUtils(
                            DriverFactory.getDriver()
                    );
        }
    }

    @Given("I navigate to Add Employee")
    public void navigateToAddEmployee() {

        initializePages();

        navigationPage.selectModule("PIM");

        By addEmployeeLink =
                By.xpath(
                        "//a[normalize-space()='Add Employee']"
                );

        waitUtils
                .waitForClickability(
                        addEmployeeLink
                )
                .click();
    }

    @When("I create an employee with unique test data")
    public void createEmployee() {

        initializePages();

        employeeData =
                TestDataFactory
                        .createUniqueEmployee();

        addEmployeePage
                .createEmployee(employeeData);
    }

    @Then("the employee personal details page should be displayed")
    public void verifyEmployeeCreated() {

        Assert.assertTrue(
                "Employee Personal Details page was not displayed",
                addEmployeePage
                        .isPersonalDetailsDisplayed()
        );
    }
}