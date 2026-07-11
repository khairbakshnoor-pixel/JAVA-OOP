package com.mycompany.bank_project;

public class SavingsAccount extends Account {

    private static final double INTEREST_RATE = 0.05;

    public SavingsAccount(int accountNumber,
                          String holderName,
                          String phone,
                          String address,
                          int pin,
                          double balance) {

        super(accountNumber,
              holderName,
              phone,
              address,
              pin,
              balance);
    }

    @Override
    public void deposit(double amount) {

       
        super.deposit(amount);

       
        balance += balance * INTEREST_RATE;
    }

    @Override
    public void display() {

        System.out.println("\n===== SAVINGS ACCOUNT =====");
        System.out.println("Account No : " + getAccountNumber());
        System.out.println("Name       : " + getHolderName());
        System.out.println("Phone      : " + getPhone());
        System.out.println("Address    : " + getAddress());
        System.out.println("Balance    : " + getBalance());
        System.out.println("Status     : " + getStatus());
    }
}