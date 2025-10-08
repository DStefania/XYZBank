package tests;

import org.openqa.selenium.Keys;
import org.testng.annotations.Test;
import pages.AccountPage;
import pages.BasePage;
import pages.LoginPage;
import sharedData.SharedData;

public class AccountTest extends SharedData{

    @Test
    public void testMethod(){

        String expectedCustomerNameText = "Harry Potter";
        String customerNameValue = "Harry Potter";
        String customerAccountNumber = "1005";
        int depositAmount = 180;
        String depositSuccessful = "Deposit Successful";
        int withdrawAmount = 30;
        String withdrawSuccessful = "Transaction successful";
        String expectedCurrency = "Pound";

        AccountPage accountPage = new AccountPage(getDriver());
        LoginPage loginPage = new LoginPage(getDriver());

        accountPage.loginCustomer(customerNameValue);

        accountPage.validateCustomerName(expectedCustomerNameText);
        accountPage.selectCustomerAccount(customerAccountNumber, Keys.ENTER );
        accountPage.validateSelectedAccount(customerAccountNumber);
        accountPage.validateCurrency(expectedCurrency);

        accountPage.interactWithDepositButton();
        accountPage.submitDepositAmount(depositAmount);
        accountPage.validateSuccessfulDepositWithdrawlMessage(depositSuccessful);
        accountPage.validateBalance();

        accountPage.interactWithWithdrawlButton();
        accountPage.submitWithdrawlAmount(withdrawAmount);
        accountPage.validateSuccessfulDepositWithdrawlMessage(withdrawSuccessful);
        accountPage.validateBalance();

        loginPage.interactWithLogoutButton();

    }
}
