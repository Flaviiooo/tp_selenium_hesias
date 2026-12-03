package fr.kevin.moment_jeux.selenium.test;

import org.eclipse.tags.shaded.org.apache.xpath.operations.Bool;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.net.MalformedURLException;
import java.net.URI;
import java.util.Map;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@ActiveProfiles("test")
public abstract class BaseTest {

    protected WebDriver driver;

//    @BeforeEach
//    void setUp() throws MalformedURLException {
//        ChromeOptions options = new ChromeOptions();
//        options.setExperimentalOption("prefs", Map.of(
//            "profile.password_manager_leak_detection", false
//        ));
//        options.addArguments("--window-size=1920,1080");
//        String gridUrl = System.getenv("GRID_URL");
//        if (gridUrl != null) {
//            driver = new RemoteWebDriver(
//                    URI.create(gridUrl).toURL(), options);
//        } else {
//            driver = new ChromeDriver(options);
//        }
//    }

    @BeforeEach
    public void setUp() throws MalformedURLException {
        String browser = System.getenv().getOrDefault("BROWSER", "chrome").toLowerCase();
        String gridUrl = System.getenv("GRID_URL");

        MutableCapabilities options;
        switch (browser){
            case "firefox" -> {
                FirefoxOptions ff = new FirefoxOptions();
                ff.addArguments("--width=1920", "--height=1080");
                options = ff;
            }
            case "chrome" -> {
                ChromeOptions ch = new ChromeOptions();
                ch.setExperimentalOption("prefs", Map.of(
                        "profile.password_manager_leak_detection", false
                ));
                ch.addArguments("--window-size=1920,1080");
                options = ch;
            }
            default -> throw new IllegalArgumentException("Navigateur inconnu : " + browser);
        }
        if (gridUrl != null) {
            driver = new RemoteWebDriver(URI.create(gridUrl).toURL(), options);
        } else {
            driver = browser.equals("firefox") ? new FirefoxDriver((FirefoxOptions) options) : new ChromeDriver((ChromeOptions) options);
        }
    }


    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

}
