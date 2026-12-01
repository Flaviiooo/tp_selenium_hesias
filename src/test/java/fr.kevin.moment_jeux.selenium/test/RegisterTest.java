package fr.kevin.moment_jeux.selenium.test;

import fr.kevin.moment_jeux.selenium.pages.HomePage;
import fr.kevin.moment_jeux.selenium.pages.LoginPage;
import fr.kevin.moment_jeux.selenium.pages.RegisterPage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegisterTest extends BaseTest {

    @Test // 3.7
    public void testRegisterNewGamer() {
        LoginPage lp = new RegisterPage(driver)
                .open()
                .fillForm(
                    "gamer123",
                    "gamer123@gmail.com",
                    "2000-10-10",
                    "gamer123"
                )
                .submit();

        assertTrue(lp.getSuccessCreatedAccountAlert().contains("Votre compte a été créé avec succès !"));

        String loggedUser = lp.loginAs("gamer123@gmail.com","gamer123")
                .getLoggedUserName();

        assertTrue(loggedUser.contains("gamer123"));
    }
}
