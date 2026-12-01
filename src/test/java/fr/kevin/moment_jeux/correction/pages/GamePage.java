package fr.kevin.moment_jeux.correction.pages;

import org.openqa.selenium.WebDriver;

public class GamePage extends BasePage {

    public GamePage(WebDriver driver) {
        super(driver);
    }

    public GamePage open() {
        goTo(GAME_URL);
        return this;
    }

}
