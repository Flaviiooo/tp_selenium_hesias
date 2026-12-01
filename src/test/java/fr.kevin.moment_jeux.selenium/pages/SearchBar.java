package fr.kevin.moment_jeux.selenium.pages;

import org.openqa.selenium.*;

import java.util.List;

public class SearchBar extends BasePage {
    private final By inputSearch = By.cssSelector("[data-search-bar-games]");
    private final By resultList = By.cssSelector("ul.search-results");
    private final By resultName = By.cssSelector("span.search-result-name");
    private final By resultGenre = By.cssSelector("small.search-result-genre");
    private final By noResult = By.cssSelector("li.search-no-result");

    protected SearchBar(WebDriver driver) {
        super(driver);
    }

    public SearchBar search(String text) {
        type(inputSearch, text);
        return this;
    }

    public List<String> getResultNames() {
        waitVisible(resultName);
        return driver.findElements(resultName).stream()
                .map(WebElement::getText)
                .toList();
    }

    public List<String> getResultGenres() {
        waitVisible(resultGenre);
        return driver.findElements(resultGenre).stream()
                .map(WebElement::getText)
                .toList();
    }

    public boolean isNoResultDisplayed() {
        try {
            waitVisible(noResult);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isResultListDisplayed() {
        return isPresent(resultList);
    }

    public SearchBar close(){
        waitVisible(inputSearch).sendKeys(Keys.ESCAPE);
        return this;
    }

    public String getInputValue(){
        return waitVisible(inputSearch).getDomProperty("value");
    }

    public GamePage openResult(String name) {
        click(By.xpath("//a[@class='search-result-link'][.//span[normalize-space()='" + name + "']]"));
        return new GamePage(driver);
    }

}
