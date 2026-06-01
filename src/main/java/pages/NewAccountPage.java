package pages;

import dto.Account;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import wrappers.*;

public class NewAccountPage extends BasePage {

    public NewAccountPage(WebDriver driver) {
        super(driver);
    }

    public NewAccountPage open() {
        driver.get("https://demo.suiteondemand.com/index.php?module=Accounts&action=EditView&return_module=" +
                "Accounts&return_action=DetailView");
        return this;
    }

    public NewAccountPage isPageOpened() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath
                ("//div[@id='EditView_tabs']/following-sibling::div[@class='buttons']/input[@title='Save']")));
        return this;
    }

    public String getShippingCity() {
        return driver.findElement(By.id("shipping_address_city")).getAttribute("value");
    }

    public NewAccountPage createAccount(Account account) {

        new Input(driver, "Name").write(account.getName());
        new Input(driver, "Fax").write(account.getFax());
        new Input(driver, "Office Phone").write(account.getPhone());
        new Input(driver, "Website").write(account.getWebsite());
        new EmailAddressInput(driver, "Email Address").write(account.getEmail(), account.getSecondEmail());

        new AddressTextarea(driver, "Billing Address", "Street").write(account.getStreet());
        new AddressInput(driver, "Billing Address", "City").write(account.getCity());
        new AddressInput(driver, "Billing Address", "State/Region").write(account.getState());
        new AddressInput(driver, "Billing Address", "Postal Code").write(account.getPostalcode());
        new AddressInput(driver, "Billing Address", "Country").write(account.getCountry());

        new Checkbox(driver, "Copy Billing Address").setValue(account.isCopyAddress());

        if (!account.isCopyAddress()) {
            new AddressTextarea(driver, "Shipping Address", "Street").write(account.getStreet());
            new AddressInput(driver, "Shipping Address", "City").write(account.getCity());
            new AddressInput(driver, "Shipping Address", "State/Region").write(account.getState());
            new AddressInput(driver, "Shipping Address", "Postal Code").write(account.getPostalcode());
            new AddressInput(driver, "Shipping Address", "Country").write(account.getCountry());
        }

        new TextArea(driver, "Description").write(account.getDescription());
        new Select(driver, "Type").select(account.getType());
        new Select(driver, "Industry").select(account.getIndustry());

        return this;
    }

    public NewAccountPage saveAccount() {
        driver.findElement(By.xpath("(//input[@id='SAVE'])[2]")).click();

        return this;
    }
}
