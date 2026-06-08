package com.igs;

import bank.Bank;
import bank.BankRules;
import mocker.FlowMocker;

public class Main
{
    static void main()
    {
        FlowMocker flowMocker=new FlowMocker();
        flowMocker.executeSimpleFlow();
    }
}
