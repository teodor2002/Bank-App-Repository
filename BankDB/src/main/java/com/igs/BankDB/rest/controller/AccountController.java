package com.igs.BankDB.rest.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.igs.BankDB.rest.model.AccountDTO;
import com.igs.BankDB.rest.service.AccountService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/accounts")
public class AccountController {
    private final AccountService accountService;

    // Constructor
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    // REST Getters
    @GetMapping("/{accountID}")
    public AccountDTO getAccountByID(
            @PathVariable UUID accountID) {

        return accountService.getAccountByID(accountID);
    }

    @GetMapping(params = "userID")
    public List<AccountDTO> getAccountsByUserID(@RequestParam UUID userID) {
        return accountService.getAccountsByUserID(userID);
    }

    @GetMapping
    public List<AccountDTO> getAllAccounts() {

        return accountService.getAllAccounts();
    }

    // REST Setters
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountDTO createAccount(
            @RequestBody AccountDTO account) {

        return accountService.createAccount(account);
    }

    @PutMapping("/{accountID}")
    public AccountDTO updateAccount(
            @PathVariable UUID accountID,
            @RequestBody AccountDTO account) {

        return accountService.updateAccount(accountID, account);
    }

    @DeleteMapping("/{accountID}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAccount(
            @PathVariable UUID accountID) {

        accountService.deleteAccount(accountID);
    }
}
