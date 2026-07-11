package com.mycompany.bank_project;

/**
 *
 * @author GT-Tech
 */
public class AccountService {

    public boolean transfer(
            Account sender,
            Account receiver,
            double amount) {

        if(sender == null || receiver == null) {

            return false;
        }

        if(amount <= 0) {

            throw new IllegalArgumentException(
                    "Amount must be greater than 0");
        }

        if(sender.getAccountNumber() ==receiver.getAccountNumber()) {

            System.out.println(
                    "Cannot transfer to the same account");

            return false;
        }

        if(sender.getStatus().equals("BLOCKED")) {

            System.out.println(
                    "Sender Account Blocked");

            return false;
        }


        if(receiver.getStatus()
                .equals("BLOCKED")) {

            System.out.println(
                    "Receiver Account Blocked");

            return false;
        }

        
        if(sender.withdraw(amount)) {

            receiver.deposit(amount);

            return true;
        }

        return false;
    }

    public boolean verifyPin( Account account, int pin) {

        if(account == null) {

            return false;
        }

        return account.verifyPin(pin);
    }
}