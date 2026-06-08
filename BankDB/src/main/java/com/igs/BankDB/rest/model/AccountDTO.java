package com.igs.BankDB.rest.model;

import com.igs.BankDB.account.AccountDetails;
import java.util.UUID;

public class AccountDTO {
    private UUID userID;
    private UUID accountID;
    private AccountDetails accountDetails;

    // Constructor
    public AccountDTO(UUID userID, UUID accountID, AccountDetails accountDetails) {
        this.userID = userID;
        this.accountID = accountID;
        this.accountDetails = accountDetails;
    }

    public AccountDTO() {
    }

    // Getters
    public UUID getUserID() {
        return userID;
    }

    public UUID getAccountID() {
        return accountID;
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

    public void setAccountDetails(AccountDetails accountDetails) {
        this.accountDetails = accountDetails;
    }
}
