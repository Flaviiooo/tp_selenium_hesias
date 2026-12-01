package fr.kevin.moment_jeux.selenium.test;

import fr.kevin.moment_jeux.selenium.pages.GamePage;
import fr.kevin.moment_jeux.selenium.pages.LoginPage;
import fr.kevin.moment_jeux.selenium.pages.RegisterPage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BaseTest {

    @Test // 1.2
    public void testLoginPageIsDisplayed() {
        String title = new LoginPage(driver)
                .open()
                .getTitle();

        assertEquals("Se connecter", title);
    }

    @Test // 1.3
    public void testGamesPageRedirectsToLogin() {
        new GamePage(driver).open();

        assertTrue(new LoginPage(driver).isDisplayed());
    }

    @Test // 1.4
    public void testNavigateBackToLogin() {
        new LoginPage(driver).open();
        RegisterPage rp = new RegisterPage(driver).open();

        rp.back();
        assertTrue(rp.getCurrentUrl().endsWith("login"));

        rp.forward();
        assertTrue(rp.getCurrentUrl().endsWith("inscription"));
    }

    @Test // 2.1
    public void testLoginFormElements() {
        LoginPage lp = new LoginPage(driver)
                .open();

        assertTrue(lp.isDisplayed());
        assertEquals("Pseudo ou email", lp.getUsernamePlaceholder());
        assertEquals("password", lp.getPasswordFieldType());
        assertEquals("Se connecter", lp.getHeading());
        assertTrue(lp.hasRegisterLink());
    }

    @Test // 3.2
    public void testLoginAsGamer() {
        String loggedUser = new LoginPage(driver)
                .open()
                .loginAs("jacklynhyde", "123")
                .getLoggedUserName();

        assertTrue(loggedUser.contains("jacklynhyde"));
    }

    @Test // 3.3
    public void testLoginWithEmail() {
        String loggedUser = new LoginPage(driver)
                .open()
                .loginAs("admin", "123")
                .getLoggedUserName();

        assertTrue(loggedUser.contains("admin"));
    }

    @Test // 3.4
    public void testLoginWithWrongPassword() {
        LoginPage lp = new LoginPage(driver)
                .open();

        String url = lp.loginAs("admin", "12345")
                .getCurrentUrl();

        assertTrue(url.contains("error"));
        assertTrue(lp.getErrorMessage().contains("Identifiants sont incorrects !"));
    }

    @Test // 3.6
    public void testLogout() {
        LoginPage lp = new LoginPage(driver)
                .open()
                .loginAs("admin", "123")
                .logout();

        assertTrue(lp.isDisplayed());
    }
}
