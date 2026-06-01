package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountDetailsPage extends BasePage {

    public AccountDetailsPage(WebDriver driver) {
        super(driver);
    }

    private final By TITLE = By.xpath("//h2[@class='module-title-text']");

    public String getTitle() {
        return driver.findElement(TITLE).getText().toLowerCase();
    }
}
