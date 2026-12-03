package fr.kevin.moment_jeux.selenium.pages;

import fr.kevin.moment_jeux.correction.utils.TestConfig;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.time.Duration;
import java.util.List;

public abstract class BasePage {

    private static final String HOST = System.getenv("GRID_URL") != null ? localIp() : "localhost";
    protected static final String BASE_URL = "http://" + HOST + ":" + TestConfig.get("server.port");
    protected static final String LOGIN_URL = BASE_URL + "/login";
    protected static final String GAME_URL = BASE_URL + "/jeu";
    protected static final String REGISTER_URL = BASE_URL + "/inscription";
    protected static final String NEW_GAME_URL = GAME_URL + "/nouveau";

    private static String localIp() {
        try (DatagramSocket socket = new DatagramSocket()) {
            socket.connect(InetAddress.getByName("8.8.8.8"), 80);
            return socket.getLocalAddress().getHostAddress();
        } catch (Exception e) {
            return "host.docker.internal";
        }
    }

    private final By html = By.tagName("html");

    protected WebDriver driver;
    private final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected void goTo(String path) {
        driver.get(path);
    }

    protected WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void waitInvisibility(By locator) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    protected void waitTitleIs(String title) {
        wait.until(ExpectedConditions.titleIs(title));
    }

    protected void waitStalenessOf(WebElement element) {
        wait.until(ExpectedConditions.stalenessOf(element));
    }

    protected void click(By locator) {
        waitClickable(locator).click();
    }

    protected void clickAndWaitReload(By locator) {
        WebElement currentPage = driver.findElement(html);
        click(locator);
        waitStalenessOf(currentPage);
    }

    protected void keyEnter(By locator) {
        waitClickable(locator).sendKeys(Keys.ENTER);
    }

    protected void keyEnterAndWaitReload(By locator) {
        WebElement currentPage = driver.findElement(html);
        keyEnter(locator);
        waitStalenessOf(currentPage);
    }

    protected void selectByText(By locator, String text) {
        new Select(waitVisible(locator)).selectByVisibleText(text);
    }

    protected void selectByTextAndWaitReload(By locator, String text) {
        WebElement currentPage = driver.findElement(html);
        selectByText(locator, text);
        waitStalenessOf(currentPage);
    }

    protected void deselectByText(By locator, String text) {
        new Select(waitVisible(locator)).deselectByVisibleText(text);
    }

    protected String getSelectedText(By locator) {
        return new Select(waitVisible(locator)).getFirstSelectedOption().getText();
    }

    protected List<String> getSelectedTexts(By locator) {
        return new Select(waitVisible(locator)).getAllSelectedOptions().stream().map(WebElement::getText).toList();
    }

    protected void type(By locator, String text) {
        WebElement field = waitVisible(locator);
        field.clear();
        field.sendKeys(text);
    }

    protected boolean isPresent(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    protected boolean isDisplayed(By locator) {
        List<WebElement> elements = driver.findElements(locator);
        return !elements.isEmpty() && elements.getFirst().isDisplayed();
    }

    public String getText(By locator) {
        return waitVisible(locator).getText();
    }

    protected List<String> getTexts(By locator) {
        return driver.findElements(locator).stream().map(WebElement::getText).toList();
    }

    protected void switchToNewTab() {
        String currentTab = driver.getWindowHandle();
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(currentTab)) {
                driver.switchTo().window(handle);
                return;
            }
        }
    }

    public boolean isExpectedUrl(String url) {
        try {
            return wait.until(ExpectedConditions.urlContains(url));
        } catch (TimeoutException e) {
            return false;
        }
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public void back() {
        driver.navigate().back();
    }

    public void forward() {
        driver.navigate().forward();
    }

}
