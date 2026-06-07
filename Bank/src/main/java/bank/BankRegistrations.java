package bank;

import account.Account;
import account.AccountDetails;
import user.User;
import user.UserDetails;

import java.util.UUID;

public class BankRegistrations {
    private Bank bank;

    // Constructor
    public BankRegistrations(Bank bank) {
        this.bank = bank;
    }



    /*
    --------------- USERS ---------------
     */
    public boolean canRegister(UserDetails details) {
        // Check already registered by cnp
        User storedUser = bank.getBankVirtualDB().getUser(details.getCnp());
        if (storedUser != null)
            return false;

        // TODO check ban or future restrictions
        return true;
    }

    public User registerNewUser(UserDetails details) {
        if (!canRegister(details))
            return null;

        return bank.getBankVirtualDB().createUser(new User(null, details));
    }

    public User updateUser(User user) {
        return bank.getBankVirtualDB().updateUser(user);
    }

    public void deleteUser(User user){
        bank.getBankVirtualDB().deleteUser(user);
    }


    /*
    --------------- ACCOUNTS ---------------
     */
    public boolean canRegister(UUID userID, AccountDetails details) {
        // TODO check max accounts for user or something like this
        return true;
    }

    public Account registerNewAccount(UUID userID, AccountDetails details) {
        if (!canRegister(userID, details))
            return null;

        return bank.getBankVirtualDB().createAccount(new Account(userID, null, bank, details));
    }

    public Account updateAccount(Account account) {
        return bank.getBankVirtualDB().updateAccount(account);
    }

    public void deleteAccount(Account account){
        bank.getBankVirtualDB().deleteAccount(account);
    }
}
