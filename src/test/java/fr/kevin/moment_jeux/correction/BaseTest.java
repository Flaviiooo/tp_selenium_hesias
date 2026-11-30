package fr.kevin.moment_jeux.correction;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BaseTest {

    protected static final String BASE_URL = "http://localhost:8081";
    protected static final String LOGIN_URL = BASE_URL + "/login";
    protected static final String GAME_URL = BASE_URL + "/jeu";
    protected static final String REGISTER_URL = BASE_URL + "/inscription";
    protected WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait =  new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    protected WebElement waitUntil(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    // 3.5
    protected void fillLoginFormAs(String username, String password, boolean asEnterKey) {
        driver.get(LOGIN_URL);

        WebElement usernameElement = waitUntil(By.name("username"));
        WebElement passwordElement = waitUntil(By.name("password"));

        usernameElement.sendKeys(username);
        passwordElement.sendKeys(password);

        if (asEnterKey) {
            passwordElement.sendKeys(Keys.ENTER);
        }
    }

}
