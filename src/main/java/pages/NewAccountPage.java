package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import wrappers.*;

public class NewAccountPage extends BasePage {

    public NewAccountPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://demo.suiteondemand.com/index.php?module=Accounts&action=EditView&return_module=" +
                "Accounts&return_action=DetailView");
    }

    public String getShippingCity() {
        return driver.findElement(By.id("shipping_address_city")).getAttribute("value");
    }
    public void createAccount(String name, String phone,String website, String fax, String street,
                              String description, String type, String industry, String city, String country,
                              String state, String postalcode, boolean copyAddress, String email, String secondEmail) {

        new Input(driver, "Name").write(name);
        new Input(driver, "Fax").write(fax);
        new Input(driver, "Office Phone").write(phone);
        new Input(driver, "Website").write(website);
        new EmailAddressInput(driver, "Email Address").write(email, secondEmail);

        new AddressTextarea(driver, "Billing Address", "Street").write(street);
        new AddressInput(driver, "Billing Address", "City").write(city);
        new AddressInput(driver, "Billing Address", "State/Region").write(state);
        new AddressInput(driver, "Billing Address", "Postal Code").write(postalcode);
        new AddressInput(driver, "Billing Address", "Country").write(country);

        new Checkbox(driver, "Copy Billing Address").setValue(copyAddress);

        if (!copyAddress) {
            new AddressInput(driver, "Shipping Address", "Street").write(street);
            new AddressInput(driver, "Shipping Address", "City").write(city);
            new AddressInput(driver, "Shipping Address", "State/Region").write(state);
            new AddressInput(driver, "Shipping Address", "Postal Code").write(postalcode);
            new AddressInput(driver, "Shipping Address", "Country").write(country);
        }

        new TextArea(driver, "Description").write(description);
        new Select(driver, "Type").select(type);
        new Select(driver, "Industry").select(industry);
    }

    public void saveAccount() {
        driver.findElement(By.xpath("(//input[@id='SAVE'])[2]")).click();
    }
}
