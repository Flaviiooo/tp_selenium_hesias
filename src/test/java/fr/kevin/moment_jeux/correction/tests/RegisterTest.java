package fr.kevin.moment_jeux.correction.tests;

import fr.kevin.moment_jeux.correction.pages.HomePage;
import fr.kevin.moment_jeux.correction.pages.LoginPage;
import fr.kevin.moment_jeux.correction.pages.RegisterPage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegisterTest extends BaseTest {

    @Test // 3.7
    public void testRegisterNewGamer() {
        LoginPage lp = new RegisterPage(driver)
                .open()
                .registerAs(
                    "gamer123",
                    "gamer123",
                    "10102000",
                    "gamer123@gmail.com"
                );

        assertTrue(lp.getSuccessCreatedAccountAlert().contains("Votre compte a été créé avec succès !"));

        String loggedUser = lp.loginAs("gamer123","gamer123")
                .getLoggedUser();

        assertTrue(loggedUser.contains("gamer123"));
    }
}
