package tests;

import org.testng.annotations.Test;
import pages.*;
import sharedData.SharedData;

public class TransactionsTest extends SharedData {

    @Test
    public void testMethod() {

        String customerNameValue = "Harry Potter";
        int depositAmount = 220;
        int withdrawAmount = 20;

        TransactionsPage transactionsPage = new TransactionsPage(getDriver());
        AccountPage accountPage = new AccountPage(getDriver());

        accountPage.loginCustomer(customerNameValue);

        accountPage.interactWithDepositButton();
        accountPage.submitDepositAmount(depositAmount);

        accountPage.interactWithTransactionButton();
        transactionsPage.validateTransactionListSize();

        transactionsPage.interactWithBackElement();

        accountPage.interactWithWithdrawlButton();
        accountPage.submitWithdrawlAmount(withdrawAmount);

        accountPage.interactWithTransactionButton();
        transactionsPage.validateTransactionListSizeAndValues(accountPage.getTransactionAmountColumn(), accountPage.getTransactionTypeColumn());

        transactionsPage.interactWithResetElement();

    }
}
