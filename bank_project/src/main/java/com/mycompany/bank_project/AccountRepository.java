
package com.mycompany.bank_project;

/**
 *
 * @author GT-Tech
 * 
 * 
 */
import java.util.ArrayList;

public class AccountRepository {

    private ArrayList<Account> accounts =
            new ArrayList<>();

    public void addAccount(Account account) {

    if(account == null) {

        throw new IllegalArgumentException(
                "Account cannot be null");
    }

    accounts.add(account);
}

    public Account searchAccount(int accountNumber) {

        for(Account acc : accounts) {

            if(acc.getAccountNumber() == accountNumber) {

                return acc;
            }
        }

        return null;
    }

    public boolean exists(int accountNumber) {

        return searchAccount( accountNumber) != null;
    }

    public boolean deleteAccount( int accountNumber) {

        Account acc =
                searchAccount(accountNumber);

        if(acc != null) {

            accounts.remove(acc);

            return true;
        }

        return false;
    }

    public ArrayList<Account>
    getAllAccounts() {

        return accounts;
    }

   public void setAccounts(ArrayList<Account> accounts) {

    if(accounts == null) {

        this.accounts = new ArrayList<>();

    } else {

        this.accounts = accounts;
    }
}
}