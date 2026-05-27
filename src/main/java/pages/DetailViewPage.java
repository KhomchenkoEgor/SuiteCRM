package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DetailViewPage extends BasePage {

    public DetailViewPage(WebDriver driver) {
        super(driver);
    }

    private final By TITLE = By.xpath("//h2[@class='module-title-text']");

    public String getTitle() {
        return driver.findElement(TITLE).getText().toLowerCase();
    }
}
