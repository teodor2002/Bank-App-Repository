package com.igs;

import bank.Bank;
import bank.BankRules;

public class Main
{
    static void main()
    {
        BankRules bankRules=new BankRules(1,5000);
        Bank bank = new Bank("Banca Transilvania", bankRules);
    }
}
