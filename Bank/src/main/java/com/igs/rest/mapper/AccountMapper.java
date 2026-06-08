package com.igs.rest.mapper;

import account.Account;
import bank.Bank;
import com.igs.rest.model.AccountDTO;

public final class AccountMapper {

    private AccountMapper() {
    }

    public static AccountDTO toDTO(Account account) {
        if (account == null) {
            return null;
        }

        AccountDTO dto = new AccountDTO();

        dto.setUserID(account.getUserID());
        dto.setAccountID(account.getAccountID());
        dto.setAccountDetails(account.getAccountDetails());

        return dto;
    }

    public static Account toAccount(AccountDTO dto, Bank bank) {
        if (dto == null) {
            return null;
        }

        Account account = new Account();

        account.setUserID(dto.getUserID());
        account.setAccountID(dto.getAccountID());
        account.setBank(bank);
        account.setAccountDetails(dto.getAccountDetails());

        return account;
    }
}