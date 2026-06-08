package mocker;

import account.Account;
import account.AccountDetails;
import account.AccountType;
import bank.Bank;
import bank.BankRules;
import user.User;
import user.UserDetails;

import java.time.LocalDate;
import java.util.Currency;

import static java.lang.IO.print;

public class FlowMocker {

    // Flow Mocker Functions
    public void executeSimpleFlow(){

        // Create Bank
        BankRules bankRules=new BankRules(1,5000);
        Bank bank = new Bank("Banca Transilvania", bankRules);

        // Create User
        UserDetails userDetails=new UserDetails(
                "5497315674428",
                "Teodor Roscan",
                "Strada Mihai Viteazu nr.27",
                LocalDate.of(2002, 6, 28),
                "0774662009",
                "teodorroscan@gmail.com"
                );

        User registeredUser = bank.getBankRegistrations().registerNewUser(userDetails);

        // Create User Account
        AccountDetails accountDetails = new AccountDetails(
                AccountType.CHECKING,
                1000,
                Currency.getInstance("EUR"),
                false
        );

        Account registeredAccount = bank.getBankRegistrations().registerNewAccount(
                registeredUser.getUserID(),
                accountDetails
        );
    }
}
