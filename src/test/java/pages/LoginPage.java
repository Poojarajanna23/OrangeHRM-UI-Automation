package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class LoginPage {

    private final WebDriver driver;

    private final By usernameInput =
            By.name("username");

    private final By passwordInput =
            By.name("password");

    private final By loginButton =
            By.cssSelector("button[type='submit']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isLoginPageDisplayed() {

        return WaitUtils
                .waitForVisibility(usernameInput)
                .isDisplayed();
    }

    public void enterUsername(String username) {

        WaitUtils.waitForVisibility(usernameInput)
                .clear();

        WaitUtils.waitForVisibility(usernameInput)
                .sendKeys(username);
    }

    public void enterPassword(String password) {

        WaitUtils.waitForVisibility(passwordInput)
                .clear();

        WaitUtils.waitForVisibility(passwordInput)
                .sendKeys(password);
    }

    public void clickLogin() {

        WaitUtils.waitForClickability(loginButton)
                .click();
    }

    public void login(String username,
                      String password) {

        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
}