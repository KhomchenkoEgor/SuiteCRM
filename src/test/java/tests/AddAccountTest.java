package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import wrappers.Input;

import static java.lang.Thread.sleep;
import static org.testng.Assert.assertEquals;

public class AddAccountTest extends BaseTest{

    @Test
    public void checkAddAccount() throws InterruptedException {
        driver.get("https://demo.suiteondemand.com/index.php?module=Users&action=Login");
        driver.findElement(By.id("user_name")).sendKeys("will");
        driver.findElement(By.id("username_password")).sendKeys("will");
        driver.findElement(By.cssSelector("[title='Log In']")).click();

        newAccountPage.open();
        //для успешного прохождения теста нужно каждый раз изменять name
        newAccountPage.createAccount(
                "test8",
                "+234567890",
                "tms.by",
                "+1234567",
                "test_street",
                "test_desc",
                "Integrator",
                "Energy",
                "Minsk",
                "Belarus",
                "Minsk",
                "236660",
                true,
                "google@gmail.com",
                "mail@mail.ru"
        );

        assertEquals(newAccountPage.getShippingCity(), "Minsk", "Город доставки не скопировался");

        newAccountPage.saveAccount();

        assertEquals(detailViewPage.getTitle(), "test8", "Too bad!");
    }
}
