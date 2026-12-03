package fr.kevin.moment_jeux.selenium.test;

import fr.kevin.moment_jeux.selenium.pages.GameListPage;
import fr.kevin.moment_jeux.selenium.pages.LoginPage;
import fr.kevin.moment_jeux.selenium.pages.RegisterPage;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Feature("Connexion")
@Severity(SeverityLevel.NORMAL)
public class LoginTest extends BaseTest {

    @Test // 1.2
    @Story("Un visiteur accède à la page de connexion")
    @Description("Vérifie que la page de connexion s'affiche avec le titre \"Se connecter\"")
    @Severity(SeverityLevel.TRIVIAL)
    public void testLoginPageIsDisplayed() {
        String title = new LoginPage(driver)
                .open()
                .getTitle();

        assertEquals("Se connecter", title);
    }

    @Test // 1.3
    @Story("Un visiteur non connecté est redirigé vers la connexion")
    @Description("Vérifie qu'un visiteur non connecté qui ouvre la liste des jeux est redirigé vers la page de connexion")
    public void testGamesPageRedirectsToLogin() {
        new GameListPage(driver).open();

        assertTrue(new LoginPage(driver).isDisplayed());
    }

    @Test // 1.4
    @Story("Un visiteur navigue entre la connexion et l'inscription")
    @Description("Vérifie que les boutons précédent et suivant du navigateur ramènent bien sur la connexion puis l'inscription")
    public void testNavigateBackToLogin() {
        new LoginPage(driver).open();
        RegisterPage rp = new RegisterPage(driver).open();

        rp.back();
        assertTrue(rp.isExpectedUrl("login"));

        rp.forward();
        assertTrue(rp.isExpectedUrl("inscription"));
    }

    @Test // 2.1
    @Story("Un visiteur accède à la page de connexion")
    @Description("Vérifie le contenu du formulaire : placeholder du pseudo, type du mot de passe, titre et lien d'inscription")
    @Severity(SeverityLevel.TRIVIAL)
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
    @Story("Un joueur se connecte avec un compte valide")
    @Description("Vérifie qu'un joueur peut se connecter avec son pseudo et que son nom apparaît une fois connecté")
    @Severity(SeverityLevel.BLOCKER)
    public void testLoginAsGamer() {
        String loggedUser = new LoginPage(driver)
                .open()
                .loginAs("jacklynhyde", "123")
                .getLoggedUserName();

        assertTrue(loggedUser.contains("jacklynhyde"));
    }

    @Test // 3.3
    @Story("Un joueur se connecte avec un compte valide")
    @Description("Vérifie qu'un administrateur peut se connecter et que son nom apparaît une fois connecté")
    @Severity(SeverityLevel.BLOCKER)
    public void testLoginWithEmail() {
        String loggedUser = new LoginPage(driver)
                .open()
                .loginAs("admin", "123")
                .getLoggedUserName();

        assertTrue(loggedUser.contains("admin"));
    }

    @Test // 3.4
    @Story("Un visiteur saisit de mauvais identifiants")
    @Description("Vérifie qu'un mot de passe incorrect affiche le message d'erreur \"Identifiants sont incorrects !\"")
    public void testLoginWithWrongPassword() {
        LoginPage lp = new LoginPage(driver)
                .open();

        lp.loginExpectingError("admin", "12345");

        assertTrue(lp.isExpectedUrl("error"));
        assertTrue(lp.getErrorMessage().contains("Identifiants sont incorrects !"));
    }

    @Test // 3.6
    @Story("Un joueur se déconnecte")
    @Description("Vérifie qu'un joueur connecté qui se déconnecte revient sur la page de connexion")
    public void testLogout() {
        LoginPage lp = new LoginPage(driver)
                .open()
                .loginAs("admin", "123")
                .logout();

        assertTrue(lp.isDisplayed());
    }
}
