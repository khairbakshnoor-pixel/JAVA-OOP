
package com.mycompany.bank_project;

import java.util.ArrayList;

public class TransactionRepository {

    private ArrayList<Transaction> transactions = new ArrayList<>();

   public void addTransaction(Transaction transaction) {

    if(transaction == null) {

        throw new IllegalArgumentException(
                "Transaction cannot be null");
    }

    transactions.add(transaction);
}

    public void showAllTransactions() {

        if(transactions.isEmpty()) {

            System.out.println("No Transactions Found");

            return;
        }

        for(Transaction t :transactions) {

            System.out.println(t);
        }
    }

    public void showTransactionsByAccount( int accountNumber) {

        boolean found = false;

        for(Transaction t :
                transactions) {

            if(t.getAccountNumber() == accountNumber) {

                System.out.println(t);

                found = true;
            }
        }

        if(!found) {

            System.out.println( "No Transactions Found");
        }
    }

    public ArrayList<Transaction> getTransactions() {

        return transactions;
    }

   public void setTransactions(
        ArrayList<Transaction> transactions) {

    if(transactions == null) {

        this.transactions =
                new ArrayList<>();

    } else {

        this.transactions =
                transactions;
    }
}
}