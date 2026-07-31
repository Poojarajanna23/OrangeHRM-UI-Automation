package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class AddEmployeePage {

    private final WebDriver driver;

    private final By addEmployeeHeading =
            By.xpath("//h6[normalize-space()='Add Employee']");

    private final By firstNameInput =
            By.name("firstName");

    private final By middleNameInput =
            By.name("middleName");

    private final By lastNameInput =
            By.name("lastName");

    private final By employeeIdInput =
            By.xpath(
                    "//label[normalize-space()='Employee Id']" +
                            "/parent::div/following-sibling::div/input"
            );

    private final By createLoginDetailsToggle =
            By.cssSelector(
                    "input[type='checkbox'] + span.oxd-switch-input"
            );

    private final By usernameInput =
            By.xpath(
                    "//label[normalize-space()='Username']" +
                            "/parent::div/following-sibling::div/input"
            );

    private final By passwordInput =
            By.xpath(
                    "//label[normalize-space()='Password']" +
                            "/parent::div/following-sibling::div/input"
            );

    private final By confirmPasswordInput =
            By.xpath(
                    "//label[normalize-space()='Confirm Password']" +
                            "/parent::div/following-sibling::div/input"
            );

    private final By enabledRadioButton =
            By.xpath(
                    "//label[normalize-space()='Enabled']" +
                            "/span[contains(@class,'oxd-radio-input')]"
            );

    private final By disabledRadioButton =
            By.xpath(
                    "//label[normalize-space()='Disabled']" +
                            "/span[contains(@class,'oxd-radio-input')]"
            );

    private final By saveButton =
            By.cssSelector("button[type='submit']");

    private final By cancelButton =
            By.xpath("//button[normalize-space()='Cancel']");

    private final By personalDetailsHeading =
            By.xpath("//h6[normalize-space()='Personal Details']");

    public AddEmployeePage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isAddEmployeePageDisplayed() {
        return WaitUtils.waitForVisibility(addEmployeeHeading)
                .isDisplayed();
    }

    public void enterFirstName(String firstName) {
        WaitUtils.waitForVisibility(firstNameInput)
                .sendKeys(firstName);
    }

    public void enterMiddleName(String middleName) {
        WaitUtils.waitForVisibility(middleNameInput)
                .sendKeys(middleName);
    }

    public void enterLastName(String lastName) {
        WaitUtils.waitForVisibility(lastNameInput)
                .sendKeys(lastName);
    }

    public void enterEmployeeId(String employeeId) {
        var employeeIdElement =
                WaitUtils.waitForVisibility(employeeIdInput);

        employeeIdElement.clear();
        employeeIdElement.sendKeys(employeeId);
    }

    public String getEmployeeId() {
        return WaitUtils.waitForVisibility(employeeIdInput)
                .getAttribute("value");
    }

    public void enableCreateLoginDetails() {
        WaitUtils.waitForClickability(createLoginDetailsToggle)
                .click();
    }

    public void enterUsername(String username) {
        WaitUtils.waitForVisibility(usernameInput)
                .sendKeys(username);
    }

    public void enterPassword(String password) {
        WaitUtils.waitForVisibility(passwordInput)
                .sendKeys(password);
    }

    public void enterConfirmPassword(String confirmPassword) {
        WaitUtils.waitForVisibility(confirmPasswordInput)
                .sendKeys(confirmPassword);
    }

    public void selectEnabledStatus() {
        WaitUtils.waitForClickability(enabledRadioButton)
                .click();
    }

    public void selectDisabledStatus() {
        WaitUtils.waitForClickability(disabledRadioButton)
                .click();
    }

    public void clickSave() {
        WaitUtils.waitForClickability(saveButton)
                .click();
    }

    public void clickCancel() {
        WaitUtils.waitForClickability(cancelButton)
                .click();
    }

    public boolean isEmployeeCreatedSuccessfully() {
        return WaitUtils.waitForVisibility(personalDetailsHeading)
                .isDisplayed();
    }

    public void addEmployee(
            String firstName,
            String middleName,
            String lastName
    ) {
        enterFirstName(firstName);

        if (middleName != null && !middleName.isBlank()) {
            enterMiddleName(middleName);
        }

        enterLastName(lastName);
        clickSave();
    }

    public void addEmployee(
            String firstName,
            String lastName
    ) {
        enterFirstName(firstName);
        enterLastName(lastName);
        clickSave();
    }
}