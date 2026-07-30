package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.ConfigReader;
import utils.WaitUtils;

import java.util.List;

public class LoginPage {

    private static final Logger LOGGER =
            LogManager.getLogger(LoginPage.class);

    private final WebDriver driver;
    private final WaitUtils waitUtils;

    private final By usernameInput =
            By.cssSelector(
                    "input[name='username']"
            );

    private final By passwordInput =
            By.cssSelector(
                    "input[name='password']"
            );

    private final By loginButton =
            By.cssSelector(
                    "button[type='submit']"
            );

    private final By invalidCredentialMessage =
            By.cssSelector(
                    ".oxd-alert-content-text"
            );

    private final By requiredFieldMessage =
            By.cssSelector(
                    ".oxd-input-field-error-message"
            );

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public void open() {

        String url =
                ConfigReader.get("base.url");

        LOGGER.info(
                "Opening OrangeHRM login page: {}",
                url
        );

        driver.get(url);
    }

    public void enterUsername(
            String username) {

        LOGGER.debug(
                "Entering username: {}",
                username
        );

        WebElement element =
                waitUtils.waitForVisibility(
                        usernameInput
                );

        element.clear();
        element.sendKeys(username);
    }

    public void enterPassword(
            String password) {

        LOGGER.debug(
                "Entering password"
        );

        WebElement element =
                waitUtils.waitForVisibility(
                        passwordInput
                );

        element.clear();
        element.sendKeys(password);
    }

    public void clickLogin() {

        LOGGER.info(
                "Clicking Login button"
        );

        waitUtils.waitForClickability(
                loginButton
        ).click();
    }

    public void login(
            String username,
            String password) {

        LOGGER.info(
                "Attempting login for user: {}",
                username
        );

        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public String getValidationMessage() {

        List<WebElement> requiredMessages =
                driver.findElements(
                        requiredFieldMessage
                );

        if (!requiredMessages.isEmpty()) {
            return requiredMessages
                    .get(0)
                    .getText();
        }

        return waitUtils
                .waitForVisibility(
                        invalidCredentialMessage
                )
                .getText();
    }
}