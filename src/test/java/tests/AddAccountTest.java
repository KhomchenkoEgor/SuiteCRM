package tests;

import dto.Account;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.AccountDetailsPage;
import pages.NewAccountPage;
import wrappers.Input;

import static dto.AccountFactory.getAccount;
import static java.lang.Thread.sleep;
import static org.testng.Assert.assertEquals;

public class AddAccountTest extends BaseTest{

    Account account1 = getAccount(
            "Integrator",
            "Energy",
            false
    );

    @Test
    public void checkAddAccount() throws InterruptedException {

        SoftAssert softAssert = new SoftAssert();

        loginStep.auth("will", "will");
        accountStep.createAccount(account1);

        NewAccountPage newAccountPage = new NewAccountPage(driver);
        AccountDetailsPage accountDetailsPage = new AccountDetailsPage(driver);
        softAssert.assertEquals(newAccountPage.getShippingCity(), account1.getCity(), "Город доставки не скопировался");

        softAssert.assertEquals(accountDetailsPage.getTitle(), account1.getName().toLowerCase(), "Too bad!");
        softAssert.assertAll();
    }
}
