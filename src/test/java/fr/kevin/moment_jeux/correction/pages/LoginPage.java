package fr.kevin.moment_jeux.correction.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By username = By.name("username");
    private final By password = By.name("password");
    private final By buttonSubmit = By.cssSelector("button[type='submit']");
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
        type(username, login);
        type(password, pwd);
        click(buttonSubmit);
        return new HomePage(driver);
    }

    public String getInvalidFeedbackText() {
        return getText(invalidFeedback);
    }

    public String getSuccessCreatedAccountAlert() {
        return getText(accountCreatedSuccess);
    }

}
