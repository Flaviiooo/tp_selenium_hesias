package fr.kevin.moment_jeux.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public abstract class AuthenticatedPage extends BasePage {

    private final By loggedUser = By.cssSelector("a.logged-user");
    private final By logoutButton = By.xpath("//button[@title='Se déconnecter']");

    protected AuthenticatedPage(WebDriver driver) {
        super(driver);
    }

    public String getLoggedUserName() {
        return getText(loggedUser);
    }

    public LoginPage logout() {
        click(logoutButton);
        return new LoginPage(driver);
    }

    public ProfilePage openProfile() {
        click(loggedUser);
        return new ProfilePage(driver);
    }

    public SearchBar getSearchBar(){
        return new SearchBar(driver);
    }

}
