
package com.mycompany.bank_project;


import java.io.*;
import java.util.ArrayList;

public class FileManager {

    private static final String ACCOUNT_FILE = "accounts.dat";

    private static final String TRANSACTION_FILE = "transactions.dat";

    public static void saveAccounts( ArrayList<Account> accounts) {

        try {

            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(
  ACCOUNT_FILE));

            out.writeObject(accounts);

            out.close();

            System.out.println(
                    "Accounts Saved");

        } catch(IOException e) {

            System.out.println(
                    "Error Saving Accounts");
        }
    }

    @SuppressWarnings("unchecked")
    public static ArrayList<Account>
    loadAccounts() {

        try {

            ObjectInputStream in =
                    new ObjectInputStream(
                            new FileInputStream(
                                    ACCOUNT_FILE));

            ArrayList<Account>
                    accounts =
                    (ArrayList<Account>)
                            in.readObject();

            in.close();

            return accounts;

        } catch(FileNotFoundException e) {

            System.out.println(
                    "No Previous Accounts Found");

        } catch(IOException e) {

            System.out.println(
                    "Error Reading Accounts");

        } catch(ClassNotFoundException e) {

            System.out.println(
                    "Class Error");
        }

        return new ArrayList<>();
    }

    public static void saveTransactions(
            ArrayList<Transaction> transactions) {

        try {

            ObjectOutputStream out =
                    new ObjectOutputStream(
                            new FileOutputStream(
                                    TRANSACTION_FILE));

            out.writeObject(transactions);

            out.close();

            System.out.println(
                    "Transactions Saved");

        } catch(IOException e) {

            System.out.println(
                    "Error Saving Transactions");
        }
    }

    @SuppressWarnings("unchecked")
    public static ArrayList<Transaction>
    loadTransactions() {

        try {

            ObjectInputStream in =
                    new ObjectInputStream(
                            new FileInputStream(
                                    TRANSACTION_FILE));

            ArrayList<Transaction>
                    transactions =(ArrayList<Transaction>)    in.readObject();

            in.close();

            return transactions;

        } catch(FileNotFoundException e) {

            System.out.println(    "No Previous Transactions Found");

        } catch(IOException e) {

            System.out.println( "Error Reading Transactions");

        } catch(ClassNotFoundException e) {

            System.out.println(    "Transaction Class Error");
        }

        return new ArrayList<>();
    }
}