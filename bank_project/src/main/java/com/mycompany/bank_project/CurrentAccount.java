
package com.mycompany.bank_project;

public class CurrentAccount extends Account {

    public CurrentAccount(int accountNumber,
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
public boolean withdraw(double amount) {

    if(amount <= 0) {

        throw new IllegalArgumentException(
                "Amount must be greater than 0");
    }

    if(balance - amount < 1000) {

        return false;
    }

    return super.withdraw(amount);
}

    @Override
    public void display() {

        System.out.println("\n===== CURRENT ACCOUNT =====");

        System.out.println("Account No : "  + getAccountNumber());

        System.out.println("Name       : " + getHolderName());

        System.out.println("Phone      : "  + getPhone());

        System.out.println("Address    : " + getAddress());

        System.out.println("Balance    : " + getBalance());

        System.out.println("Status     : " + getStatus());
    }
}
