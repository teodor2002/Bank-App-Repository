package bank;

import account.Account;

public class BankOperations {
    private Bank bank;

    // Constructor
    public BankOperations(Bank bank) {
        this.bank = bank;
    }

    // Authorization
    private boolean checkOperationAmount(float amount){
        return amount > bank.getRules().getMinOperationAmount() && amount < bank.getRules().getMaxOperationAmount();
    }

    public boolean authorizeDeposit(Account account, float amount){
        if(account.getAccountDetails().isFrozen())
            return false;

        return checkOperationAmount(amount);
    }

    public boolean authorizePayment(Account sender, Account receiver, float amount){
        if(sender.getAccountDetails().isFrozen() || receiver.getAccountDetails().isFrozen())
            return false;

        if(sender.getAccountDetails().getBalance()<amount)
            return false;

        return checkOperationAmount(amount);
    }

    public boolean authroizeTransfer(Account sender, Account receiver, float amount){
        if(sender.getAccountDetails().isFrozen() || receiver.getAccountDetails().isFrozen())
            return false;

        if(sender.getAccountDetails().getBalance()<amount)
            return false;

        return checkOperationAmount(amount);
    }

    // Action
    public boolean depositFunds(Account user, float amount){
        float newUserBalance = user.getAccountDetails().getBalance() + amount;
        user.getAccountDetails().setBalance(newUserBalance);

        bank.getBankVirtualDB().updateAccount(user);

        return true;
    }

    public boolean transferFunds(Account sender, Account receiver, float amount){
        float newSenderBalance = sender.getAccountDetails().getBalance() - amount;
        sender.getAccountDetails().setBalance(newSenderBalance);

        float newReceiverBalance = receiver.getAccountDetails().getBalance() + amount;
        receiver.getAccountDetails().setBalance(newReceiverBalance);

        bank.getBankVirtualDB().updateAccount(sender);
        bank.getBankVirtualDB().updateAccount(receiver);

        return true;
    }

    public boolean freezeAccount(Account account, boolean newFrozen){
        account.freezeAccount(newFrozen);

        bank.getBankVirtualDB().updateAccount(account);

        return true;
    }
}
