package fr.kevin.moment_jeux.correction;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LoginTest extends BaseTest {

    @Test
    public void testLoginPageIsDisplayed() {
        driver.get(LOGIN_URL);
        assertEquals("Se connecter", driver.getTitle());
    }

}
