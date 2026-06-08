package bank;

import account.Account;
import com.igs.rest.mapper.AccountMapper;
import com.igs.rest.mapper.UserMapper;
import com.igs.rest.model.AccountDTO;
import com.igs.rest.model.UserDTO;
import com.igs.rest.provider.AccountREST;
import com.igs.rest.provider.UserREST;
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
            users.add(UserMapper.toUser(fetchedDTO));
        }

        return users;
    }

    public User getUser(UUID userID) {
        UserDTO fetchedDTO = userREST.getUser(userID);
        return UserMapper.toUser(fetchedDTO);
    }

    public User getUser(String cnp) {
        UserDTO fetchedDTO = userREST.getUserByCnp(cnp);
        return UserMapper.toUser(fetchedDTO);
    }

    // User updaters
    public User createUser(User newUser) {
        UserDTO receivedDTO = userREST.createUser(UserMapper.toDTO(newUser));
        return UserMapper.toUser(receivedDTO);
    }

    public User updateUser(User userToUpdate) {
        UserDTO receivedDTO = userREST.updateUser(UserMapper.toDTO(userToUpdate));
        return UserMapper.toUser(receivedDTO);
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
            accounts.add(AccountMapper.toAccount(fetchedAccount, bank));
        }

        return accounts;
    }

    public List<Account> getUserAccounts(UUID userID) {
        List<AccountDTO> fetchedAccounts = accountREST.getAccountsByUserID(userID);
        List<Account> accounts = new ArrayList<>();

        for (AccountDTO fetchedAccount : fetchedAccounts) {
            accounts.add(AccountMapper.toAccount(fetchedAccount, bank));
        }

        return accounts;
    }

    public Account getAccount(UUID accountID) {
        AccountDTO fetchedAccount = accountREST.getAccountByID(accountID);
        return AccountMapper.toAccount(fetchedAccount, bank);
    }

    // Account updaters
    public Account createAccount(Account newAccount) {
        AccountDTO receivedDTO = accountREST.createAccount(AccountMapper.toDTO(newAccount));
        return AccountMapper.toAccount(receivedDTO, bank);
    }

    public Account updateAccount(Account accountToUpdate) {
        AccountDTO receivedDTO = accountREST.updateAccount(AccountMapper.toDTO(accountToUpdate));
        return AccountMapper.toAccount(receivedDTO, bank);
    }

    public void deleteAccount(Account accountToDelete) {
        accountREST.deleteAccount(accountToDelete.getAccountID());
    }
}
