package com.igs.BankDB.account;

import java.util.Currency;

public class AccountDetails {
    private AccountType type;
    private float balance;
    private Currency currency;
    private boolean frozen;

    // Constructor
    public AccountDetails(AccountType type, float balance, Currency currency, boolean frozen) {
        this.type = type;
        this.balance = balance;
        this.currency = currency;
        this.frozen = frozen;
    }

    public AccountDetails() {
    }

    // Getters
    public AccountType getType() {
        return type;
    }

    public float getBalance() {
        return balance;
    }

    public Currency getCurrency() {
        return currency;
    }

    public boolean isFrozen() {
        return frozen;
    }

    // Setters
    public void setType(AccountType type) {
        this.type = type;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public void setFrozen(boolean frozen) {
        this.frozen = frozen;
    }
}
