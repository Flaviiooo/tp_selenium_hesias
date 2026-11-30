package fr.kevin.moment_jeux.correction;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public abstract class BaseTest {

    protected static final String BASE_URL = "http://localhost:8081";
    protected static final String LOGIN_URL = BASE_URL + "/login";
    protected static final String GAME_URL = BASE_URL + "/jeu";
    protected static final String REGISTER_URL = BASE_URL + "/inscription";
    protected WebDriver driver;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        // Attente implicite !
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

}
