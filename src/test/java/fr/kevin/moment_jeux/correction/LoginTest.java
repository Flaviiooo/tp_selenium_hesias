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

    @Test // 2.1
    public void testLoginFormElements() {
        driver.get(LOGIN_URL);

        WebElement username = waitUntil(By.name("username"));
        assertTrue(username.isDisplayed());
        assertEquals("Pseudo ou email", username.getDomAttribute("placeholder"));

        WebElement password = waitUntil(By.name("password"));
        assertEquals("password", password.getDomAttribute("type"));

        WebElement title = waitUntil(By.tagName("h1"));
        assertEquals("Se connecter", title.getText());

        assertTrue(waitUntil(By.partialLinkText("S'inscrire")).isDisplayed());
    }

    @Test // 3.2
    public void testLoginAsGamer() {
        fillLoginFormAs("jacklynhyde", "123", false);

        WebElement submit = waitClickable(By.cssSelector("button[type='submit']"));
        submit.click();

        assertTrue(waitUntil(By.cssSelector("a.logged-user")).getText().contains("jacklynhyde"));
    }

    @Test // 3.3
    public void testLoginWithEmail() {
        fillLoginFormAs("admin", "123", true);

        assertTrue(waitUntil(By.cssSelector("a.logged-user")).getText().contains("admin"));
    }

    @Test // 3.4
    public void testLoginWithWrongPassword() {
        fillLoginFormAs("admin", "12345", true);

        assertTrue(Objects.requireNonNull(driver.getCurrentUrl()).contains("error"));
        assertTrue(waitUntil(By.cssSelector("p.invalid-feedback")).getText().contains("Identifiants sont incorrects !"));
    }

    @Test // 3.6
    public void testLogout() {
        fillLoginFormAs("admin", "123", true);

        WebElement buttonLogout = waitClickable(By.xpath("//button[@title='Se déconnecter']"));
        buttonLogout.click();

        assertTrue(Objects.requireNonNull(driver.getCurrentUrl()).endsWith("login"));

        testGamesPageRedirectsToLogin();
    }

}
