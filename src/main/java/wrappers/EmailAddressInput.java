package wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EmailAddressInput {

    WebDriver driver;
    String label;

    public EmailAddressInput(WebDriver driver, String label) {
        this.driver = driver;
        this.label = label;
    }

    public void write(String text, String secondEmail){
        driver.findElement(By.xpath(String.format(
                "//*[contains(text(), '%s')]//ancestor::tr//button[contains(@id, '_email_widget_add')] " +
                        "| //button[contains(@id, '_email_widget_add')]", label))).click();
        driver.findElement(By.xpath("//input[contains(@id, 'emailAddress') and @type='email']")).sendKeys(text);
    }
}
