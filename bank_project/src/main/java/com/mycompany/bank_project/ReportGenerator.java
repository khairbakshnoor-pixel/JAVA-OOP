package com.mycompany.bank_project;

import java.util.ArrayList;

public class ReportGenerator {

    public void showStatistics(ArrayList<Account> accounts) {

        int savingsCount = 0;
        int currentCount = 0;

        double totalBalance = 0;

        double highestBalance = 0;

        String richestCustomer = "N/A";

        for(Account acc : accounts) {

            totalBalance +=acc.getBalance();

            if(acc instanceof SavingsAccount) {

                savingsCount++;
            }

            if(acc instanceof CurrentAccount) {

                currentCount++;
            }

            if(acc.getBalance()> highestBalance) {

                highestBalance =acc.getBalance();

                richestCustomer =
                        acc.getHolderName();
            }
        }

        System.out.println(
                "\n===== BANK STATISTICS =====");

        System.out.println( "Total Accounts : " + accounts.size());

        System.out.println("Savings Accounts : " + savingsCount);

        System.out.println( "Current Accounts : "  + currentCount);

        System.out.println("Total Balance : "+ totalBalance);

        System.out.println( "Highest Balance : " + highestBalance);

        System.out.println(  "Richest Customer : "+ richestCustomer);
    }
}