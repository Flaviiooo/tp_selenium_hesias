package fr.kevin.moment_jeux.correction.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private final By loggedUser = By.cssSelector("a.logged-user");
    private final By logoutButton = By.xpath("//button[@title='Se déconnecter']");

    protected HomePage(WebDriver driver) {
        super(driver);
    }

    public String getLoggedUser() {
        return getText(loggedUser);
    }

    public LoginPage clickLogoutButton() {
        click(logoutButton);
        return new LoginPage(driver);
    }

}
