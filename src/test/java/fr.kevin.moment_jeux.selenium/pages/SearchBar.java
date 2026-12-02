package fr.kevin.moment_jeux.selenium.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SearchBar extends BasePage {

    private static final Duration absenceTimeout = Duration.ofSeconds(1);

    private final By inputSearch = By.cssSelector("[data-search-bar-games]");
    private final By resultList = By.cssSelector("ul.search-results");
    private final By resultName = By.cssSelector("span.search-result-name");
    private final By resultGenre = By.cssSelector("small.search-result-genre");
    private final By noResult = By.cssSelector("li.search-no-result");

    protected SearchBar(WebDriver driver) {
        super(driver);
    }

    public SearchBar search(String text) {
        List<WebElement> previousList = driver.findElements(resultList);
        waitVisible(inputSearch).sendKeys(Keys.chord(Keys.CONTROL, "a"), text);
        if (!previousList.isEmpty()) {
            waitStalenessOf(previousList.getFirst());
        }
        return this;
    }

    public List<String> getResultNames() {
        waitVisible(resultList);
        return getTexts(resultName);
    }

    public List<String> getResultGenres() {
        waitVisible(resultList);
        return getTexts(resultGenre);
    }

    public boolean isNoResultDisplayed() {
        try {
            return waitVisible(noResult).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isResultListDisplayed() {
        try {
            new WebDriverWait(driver, absenceTimeout).until(ExpectedConditions.visibilityOfElementLocated(resultList));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public SearchBar close() {
        waitVisible(inputSearch).sendKeys(Keys.ESCAPE);
        waitInvisibility(resultList);
        return this;
    }

    public String getInputValue() {
        return waitVisible(inputSearch).getDomProperty("value");
    }

    public GamePage openResult(String name) {
        waitVisible(resultList);
        click(By.xpath("//a[contains(@class, 'search-result-link')][span[@class='search-result-name' and text()='" + name + "']]"));
        waitTitleIs(name);
        return new GamePage(driver);
    }

}
