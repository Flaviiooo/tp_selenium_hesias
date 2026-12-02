package fr.kevin.moment_jeux.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class RegisterPage extends BasePage {

    private final By nickname = By.name("nickname");
    private final By email = By.name("email");
    private final By birthedAt = By.name("birthedAt");
    private final By password = By.name("password");
    private final By submit = By.cssSelector("button[type='submit']");
    private final By errors = By.className("invalid-feedback");
    private final By nicknameError = By.id("nickname.errors");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public RegisterPage open() {
        goTo(REGISTER_URL);
        return this;
    }

    public RegisterPage fillForm(String nick, String mail, String birthDate, String pwd) {
        type(nickname, nick);
        type(email, mail);
        type(birthedAt, birthDate);
        type(password, pwd);
        return this;
    }

    public LoginPage submit() {
        keyEnterAndWaitReload(password);
        return new LoginPage(driver);
    }

    public RegisterPage submitExpectingErrors() {
        clickAndWaitReload(submit);
        return this;
    }

    public List<String> getErrorMessages() {
        waitVisible(errors);
        return driver.findElements(errors).stream()
                .map(WebElement::getText)
                .toList();
    }

    public String getNicknameError() {
        return getText(nicknameError);
    }

}
