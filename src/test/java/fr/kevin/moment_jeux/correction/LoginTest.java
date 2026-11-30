package fr.kevin.moment_jeux.correction;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BaseTest {

    @Test // 1.2
    public void testLoginPageIsDisplayed() {
        driver.get(LOGIN_URL);
        assertEquals("Se connecter", driver.getTitle());
    }

    @Test // 1.3
    public void testGamesPageRedirectsToLogin() {
        driver.get(GAME_URL);
        assertTrue(Objects.requireNonNull(driver.getCurrentUrl()).endsWith("login"));
    }

    @Test // 1.4
    public void testNavigateBackToLogin() {
        driver.get(LOGIN_URL);
        driver.get(REGISTER_URL);

        driver.navigate().back();
        assertTrue(Objects.requireNonNull(driver.getCurrentUrl()).endsWith("login"));

        driver.navigate().forward();
        assertTrue(Objects.requireNonNull(driver.getCurrentUrl()).endsWith("inscription"));
    }

    @Test
    public void testLoginFormElements() {
        driver.get(LOGIN_URL);

        WebElement username = driver.findElement(By.name("username"));
        assertTrue(username.isDisplayed());
        assertEquals("Pseudo ou email", username.getDomAttribute("placeholder"));

        WebElement password = driver.findElement(By.name("password"));
        assertEquals("password", password.getDomAttribute("type"));

        WebElement title = driver.findElement(By.tagName("h1"));
        assertEquals("Se connecter", title.getText());

        assertTrue(driver.findElement(By.partialLinkText("S'inscrire")).isDisplayed());
    }

}
