package account;

import bank.Bank;
import bank.BankOperations;
import rest.model.AccountDTO;
import user.User;

import java.util.UUID;


public class Account {
    private UUID userID;
    private UUID accountID;
    private Bank bank;
    private AccountDetails accountDetails;

    // Constructor
    public Account(UUID userID, UUID accountID, Bank bank, AccountDetails accountDetails) {
        this.userID = userID;
        this.accountID = accountID;
        this.bank = bank;
        this.accountDetails = accountDetails;
    }

    public Account(AccountDTO dto, Bank bank){
        this.userID=dto.getUserID();
        this.accountID=dto.getAccountID();
        this.accountDetails=dto.getAccountDetails();
        this.bank=bank;
    }

    public Account() {
    }

    // Getters
    public UUID getUserID() {
        return userID;
    }

    public UUID getAccountID() {
        return accountID;
    }

    public Bank getBank() {
        return bank;
    }

    public AccountDetails getAccountDetails() {
        return accountDetails;
    }

    // Setters
    public void setUserID(UUID userID) {
        this.userID = userID;
    }

    public void setAccountID(UUID accountID) {
        this.accountID = accountID;
    }

    public void setBank(Bank bank) {
        this.bank = bank;
    }

    public void setAccountDetails(AccountDetails accountDetails) {
        this.accountDetails = accountDetails;
    }

    // Functions
    public boolean depositFunds(float amount){
        BankOperations bankOperations = bank.getBankOperations();

        if(!bankOperations.authorizeDeposit(this, amount))
            return false;

        return bankOperations.depositFunds(this, amount);
    }

    public boolean payWithFunds(Account other, float amount){
        BankOperations bankOperations = bank.getBankOperations();

        if(!bankOperations.authorizePayment(this, other, amount))
            return false;

        return bankOperations.transferFunds(this, other, amount);
    }

    public boolean transferFunds(Account other, float amount){
        BankOperations bankOperations = bank.getBankOperations();

        if(!bankOperations.authroizeTransfer(this, other, amount))
            return false;

        return bankOperations.transferFunds(this, other, amount);
    }

    public boolean freezeAccount(boolean newFrozen){
        BankOperations bankOperations = bank.getBankOperations();

        bankOperations.freezeAccount(this, newFrozen);
        return true;
    }
}
