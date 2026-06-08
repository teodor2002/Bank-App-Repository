package com.igs.BankDB.db.account;

import com.igs.BankDB.account.AccountDetails;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "accounts")
public class AccountEntity {
    @Id
    @GeneratedValue
    private UUID accountID;
    @Column(nullable = false)
    private UUID userID;
    @Embedded
    private AccountDetails accountDetails;

    // Constructor
    public AccountEntity(UUID accountID, UUID userID, AccountDetails accountDetails) {
        this.accountID = accountID;
        this.userID = userID;
        this.accountDetails = accountDetails;
    }

    public AccountEntity() {
    }

    // Getters
    public UUID getAccountID() {
        return accountID;
    }

    public UUID getUserID() {
        return userID;
    }

    public AccountDetails getAccountDetails() {
        return accountDetails;
    }

    // Setters
    public void setAccountID(UUID accountID) {
        this.accountID = accountID;
    }

    public void setUserID(UUID userID) {
        this.userID = userID;
    }

    public void setAccountDetails(AccountDetails accountDetails) {
        this.accountDetails = accountDetails;
    }
}
