package tests;

import org.testng.annotations.Test;
import pages.*;
import sharedData.SharedData;

public class ManagerTest extends SharedData {

    @Test
    public void testMethod() {
        String firstName = "Johnica";
        String lastName = "Smith";
        String postCode = "200123";
        String nameValue = "Johnica Smith";
        String currencyValue = "Dollar";
        int accountNumber = 1016 ;
        int tableSize = 5;

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.interactWithBankManagerLoginElement();

        ManagerActionsFacade managerActionsFacade = new ManagerActionsFacade(getDriver());

        managerActionsFacade.validateCustomerListSize(tableSize);
        managerActionsFacade.addCustomer(firstName, lastName, postCode);
        managerActionsFacade.validateCustomerListSize(tableSize+1);
        managerActionsFacade.openAccount(nameValue, currencyValue);
        managerActionsFacade.validateNewCustomer(tableSize, firstName, lastName, postCode, accountNumber);
        managerActionsFacade.deleteCustomer(firstName);
        managerActionsFacade.validateCustomerListSize(tableSize);

        loginPage.interactWithHomeButton();

    }

}
