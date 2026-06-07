package rest.model;

import account.AccountDetails;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.util.UUID;

@Entity
public class AccountDTO {
    private UUID userID;
    @Id
    private UUID accountID;
    @Embedded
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
