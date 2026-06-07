package bank;

import account.Account;
import rest.model.AccountDTO;
import rest.model.UserDTO;
import rest.provider.AccountREST;
import rest.provider.UserREST;
import user.User;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class BankVirtualDB {
    private Bank bank;
    private AccountREST accountREST;
    private UserREST userREST;
    private String baseURL;

    // Constructor
    public BankVirtualDB(Bank bank, String baseURL) {
        this.bank = bank;
        this.baseURL = baseURL;
        accountREST = new AccountREST(baseURL);
        userREST = new UserREST(baseURL);
    }

    // Getters
    public Bank getBank() {
        return bank;
    }

    public String getBaseURL() {
        return baseURL;
    }



    /*
    --------------- USERS ---------------
     */

    // User getters
    public List<User> getUsers() {
        List<UserDTO> fetchedDTOs = userREST.getUsers();
        List<User> users = new ArrayList<>();

        for (UserDTO fetchedDTO : fetchedDTOs) {
            users.add(new User(fetchedDTO));
        }

        return users;
    }

    public User getUser(UUID userID) {
        UserDTO fetchedDTO = userREST.getUser(userID);
        User user = new User(fetchedDTO);

        return user;
    }

    public User getUser(String cnp) {
        UserDTO fetchedDTO = userREST.getUserByCnp(cnp);
        User user = new User(fetchedDTO);

        return user;
    }

    // User updaters
    public User createUser(User newUser) {
        UserDTO receivedDTO = userREST.createUser(new UserDTO(newUser));
        User user = new User(receivedDTO);

        return user;
    }

    public User updateUser(User userToUpdate) {
        UserDTO receivedDTO = userREST.updateUser(new UserDTO(userToUpdate));
        User user = new User(receivedDTO);

        return user;
    }

    public void deleteUser(User userToDelete) {
        userREST.deleteUser(userToDelete.getUserID());
    }


    /*
    --------------- ACCOUNTS ---------------
     */
    public List<Account> getAccounts() {
        List<AccountDTO> fetchedAccounts = accountREST.getAllAccounts();
        List<Account> accounts = new ArrayList<>();

        for (AccountDTO fetchedAccount : fetchedAccounts) {
            accounts.add(new Account(fetchedAccount, bank));
        }

        return accounts;
    }

    public List<Account> getUserAccounts(UUID userID) {
        List<AccountDTO> fetchedAccounts = accountREST.getAccountsByUserID(userID);
        List<Account> accounts = new ArrayList<>();

        for (AccountDTO fetchedAccount : fetchedAccounts) {
            accounts.add(new Account(fetchedAccount, bank));
        }

        return accounts;
    }

    public Account getAccount(UUID accountID) {
        AccountDTO fetchedAccount = accountREST.getAccountByID(accountID);
        Account account = new Account(fetchedAccount, bank);

        return account;
    }

    // Account updaters
    public Account createAccount(Account newAccount) {
        AccountDTO receivedDTO = accountREST.createAccount(new AccountDTO(newAccount));
        Account account = new Account(receivedDTO, bank);

        return account;
    }

    public Account updateAccount(Account accountToUpdate) {
        AccountDTO receivedDTO = accountREST.updateAccount(new AccountDTO(accountToUpdate));
        Account account = new Account(receivedDTO, bank);

        return account;
    }

    public void deleteAccount(Account accountToDelete) {
        accountREST.deleteAccount(accountToDelete.getAccountID());
    }
}
