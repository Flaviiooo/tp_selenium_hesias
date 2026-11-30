package fr.kevin.moment_jeux.correction;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegisterTest extends BaseTest {

    @Test // 3.7
    public void testRegisterNewGamer() {
        driver.get(REGISTER_URL);

        WebElement inputNickname = waitUntil(By.name("nickname"));
        WebElement inputEmail = waitUntil(By.name("email"));
        WebElement inputBirthedAt = waitUntil(By.name("birthedAt"));
        WebElement inputPassword = waitUntil(By.name("password"));

        inputNickname.sendKeys("gamer123");
        inputEmail.sendKeys("gamer123@gmail.com");
        inputBirthedAt.sendKeys("2000-10-10");
        inputPassword.sendKeys("gamer123");
        inputPassword.sendKeys(Keys.ENTER);

        assertTrue(Objects.requireNonNull(driver.getCurrentUrl()).endsWith("login"));
        assertTrue(waitUntil(By.cssSelector("div.alert")).getText().contains("Votre compte a été créé avec succès !"));

        fillLoginFormAs("gamer123", "gamer123", true);
        assertTrue(waitUntil(By.cssSelector("a.logged-user")).getText().contains("gamer123"));
    }
}
