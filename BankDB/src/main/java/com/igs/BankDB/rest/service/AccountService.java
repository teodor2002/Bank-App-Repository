package com.igs.BankDB.rest.service;

import com.igs.BankDB.db.account.AccountEntity;
import com.igs.BankDB.db.account.AccountRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.igs.BankDB.rest.mapper.AccountMapper;
import com.igs.BankDB.rest.model.AccountDTO;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class AccountService {
    private final AccountRepository accountRepository;
    private final AccountMapper accountMapper;

    public AccountService(AccountRepository accountRepository, AccountMapper accountMapper) {
        this.accountRepository = accountRepository;
        this.accountMapper = accountMapper;
    }

    // Service Getters
    public AccountDTO getAccountByID(UUID accountID) {

        AccountEntity entity = accountRepository.findById(accountID)
                .orElseThrow(() -> new ResponseStatusException( HttpStatus.NOT_FOUND, "Account not found"));

        return accountMapper.toDTO(entity);
    }

    public List<AccountDTO> getAccountsByUserID(UUID userID) {

        return accountRepository.findByUserID(userID)
                .stream()
                .map(accountMapper::toDTO)
                .toList();
    }

    public List<AccountDTO> getAllAccounts() {

        return accountRepository.findAll()
                .stream()
                .map(accountMapper::toDTO)
                .toList();
    }

    // Service Setters
    public AccountDTO createAccount(AccountDTO account) {

        AccountEntity entity = accountMapper.toEntity(account);

        AccountEntity saved = accountRepository.save(entity);

        return accountMapper.toDTO(saved);
    }

    public AccountDTO updateAccount(UUID accountID, AccountDTO account) {

        AccountEntity existing = accountRepository.findById(accountID)
                .orElseThrow(() -> new ResponseStatusException( HttpStatus.NOT_FOUND, "Account not found"));

        existing.setUserID(account.getUserID());
        existing.setAccountDetails(account.getAccountDetails());

        AccountEntity updated = accountRepository.save(existing);

        return accountMapper.toDTO(updated);
    }

    public void deleteAccount(UUID accountID) {

        accountRepository.deleteById(accountID);
    }
}
