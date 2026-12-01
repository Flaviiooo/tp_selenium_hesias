package fr.kevin.moment_jeux.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By username = By.name("username");
    private final By password = By.name("password");
    private final By buttonSubmit = By.cssSelector("button[type='submit']");
    private final By heading = By.tagName("h1");
    private final By registerLink = By.cssSelector("a[href='/inscription']");
    private final By invalidFeedback = By.cssSelector("p.invalid-feedback");
    private final By accountCreatedSuccess = By.cssSelector("div.alert");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        goTo(LOGIN_URL);
        return this;
    }

    public HomePage loginAs(String login, String pwd) {
        fillAndSubmit(login, pwd);
        return new HomePage(driver);
    }

    public HomePage loginWithEnter(String login, String pwd) {
        type(username, login);
        type(password, pwd);
        keyEnter(password);
        return new HomePage(driver);
    }

    public LoginPage loginExpectingError(String login, String pwd) {
        fillAndSubmit(login, pwd);
        return this;
    }

    public String getErrorMessage() {
        return getText(invalidFeedback);
    }

    public String getUsernamePlaceholder() {
        return waitVisible(username).getDomAttribute("placeholder");
    }

    public String getPasswordFieldType() {
        return waitVisible(password).getDomAttribute("type");
    }

    public String getHeading() {
        return getText(heading);
    }

    public boolean hasRegisterLink() {
        return isPresent(registerLink);
    }

    public RegisterPage goToRegister() {
        click(registerLink);
        return new RegisterPage(driver);
    }

    public boolean isDisplayed() {
        try {
            waitVisible(username);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public String getSuccessCreatedAccountAlert() {
        return getText(accountCreatedSuccess);
    }

    private void fillAndSubmit(String login, String pwd) {
        type(username, login);
        type(password, pwd);
        click(buttonSubmit);
    }

}
