package pages;

import model.EmployeeData;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class AddEmployeePage {

    private static final Logger LOGGER =
            LogManager.getLogger(
                    AddEmployeePage.class
            );

    private final WaitUtils waitUtils;

    private final By firstNameInput =
            By.cssSelector(
                    "input[name='firstName']"
            );

    private final By middleNameInput =
            By.cssSelector(
                    "input[name='middleName']"
            );

    private final By lastNameInput =
            By.cssSelector(
                    "input[name='lastName']"
            );

    private final By saveButton =
            By.cssSelector(
                    "button[type='submit']"
            );

    private final By personalDetailsHeading =
            By.xpath(
                    "//h6[normalize-space()='Personal Details']"
            );

    public AddEmployeePage(WebDriver driver) {
        this.waitUtils = new WaitUtils(driver);
    }

    public void enterEmployeeInformation(
            EmployeeData employee) {

        LOGGER.info(
                "Entering employee information for: {}",
                employee.getFullName()
        );

        waitUtils
                .waitForVisibility(firstNameInput)
                .sendKeys(employee.getFirstName());

        waitUtils
                .waitForVisibility(middleNameInput)
                .sendKeys(employee.getMiddleName());

        waitUtils
                .waitForVisibility(lastNameInput)
                .sendKeys(employee.getLastName());
    }

    public void clickSave() {

        LOGGER.info(
                "Saving employee"
        );

        waitUtils
                .waitForClickability(saveButton)
                .click();
    }

    public void createEmployee(
            EmployeeData employee) {

        enterEmployeeInformation(employee);
        clickSave();
    }

    public boolean isPersonalDetailsDisplayed() {

        return waitUtils
                .waitForVisibility(
                        personalDetailsHeading
                )
                .isDisplayed();
    }
}