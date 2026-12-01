package fr.kevin.moment_jeux.correction.tests;

import fr.kevin.moment_jeux.correction.pages.GamePage;
import fr.kevin.moment_jeux.correction.pages.LoginPage;
import fr.kevin.moment_jeux.correction.pages.RegisterPage;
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
        boolean isLoginUrl = new GamePage(driver)
                .open()
                .isExpectedUrl("login");

        assertTrue(isLoginUrl);
    }

    @Test // 1.4
    public void testNavigateBackToLogin() {
        new LoginPage(driver).open();
        RegisterPage rp = new RegisterPage(driver).open();

        rp.back();
        assertTrue(rp.isExpectedUrl("login"));

        rp.forward();
        assertTrue(rp.isExpectedUrl("inscription"));
    }

    @Test // 2.1
    public void testLoginFormElements() {
//        LoginPage lp = new LoginPage(driver)
//                .open();
//
//        WebElement username = waitUntil(By.name("username"));
//        assertTrue(username.isDisplayed());
//        assertEquals("Pseudo ou email", username.getDomAttribute("placeholder"));
//
//        WebElement password = waitUntil(By.name("password"));
//        assertEquals("password", password.getDomAttribute("type"));
//
//        WebElement title = waitUntil(By.tagName("h1"));
//        assertEquals("Se connecter", title.getText());
//
//        assertTrue(waitUntil(By.partialLinkText("S'inscrire")).isDisplayed());
    }

    @Test // 3.2
    public void testLoginAsGamer() {
        String loggedUser = new LoginPage(driver)
                .open()
                .loginAs("jacklynhyde", "123")
                .getLoggedUser();

        assertTrue(loggedUser.contains("jacklynhyde"));
    }

    @Test // 3.3
    public void testLoginWithEmail() {
        String loggedUser = new LoginPage(driver)
                .open()
                .loginAs("admin", "123")
                .getLoggedUser();

        assertTrue(loggedUser.contains("admin"));
    }

    @Test // 3.4
    public void testLoginWithWrongPassword() {
        LoginPage lp = new LoginPage(driver)
                .open();

        boolean hasError = lp.loginAs("admin", "12345")
                .isExpectedUrl("error");

        assertTrue(hasError);
        assertTrue(lp.getInvalidFeedbackText().contains("Identifiants sont incorrects !"));
    }

    @Test // 3.6
    public void testLogout() {
        LoginPage lp = new LoginPage(driver)
                .open()
                .loginAs("admin", "123")
                .clickLogoutButton();

        assertTrue(lp.isExpectedUrl("login"));
    }

}
