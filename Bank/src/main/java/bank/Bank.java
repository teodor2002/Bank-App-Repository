package bank;

import account.Account;

public class Bank {
    private String name;
    private BankRules rules;
    private BankVirtualDB bankVirtualDB;
    private BankOperations bankOperations;
    private BankRegistrations bankRegistrations;

    // Constructor
    public Bank(String name, BankRules rules) {
        this.name = name;
        this.rules = rules;
        bankVirtualDB = new BankVirtualDB(this, "http://localhost:8081");
        bankOperations = new BankOperations(this);
        bankRegistrations = new BankRegistrations(this);
    }

    // Getters
    public String getName() {
        return name;
    }

    public BankRules getRules() {
        return rules;
    }

    public BankVirtualDB getBankVirtualDB() {
        return bankVirtualDB;
    }

    public BankOperations getBankOperations() {
        return bankOperations;
    }

    public BankRegistrations getBankRegistrations() {
        return bankRegistrations;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setRules(BankRules rules) {
        this.rules = rules;
    }
}
