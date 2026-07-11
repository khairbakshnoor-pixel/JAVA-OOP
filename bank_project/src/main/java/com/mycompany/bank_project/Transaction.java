
package com.mycompany.bank_project;

/**
 *
 * @author GT-Tech
 */
import java.io.Serializable;
import java.time.LocalDateTime;

public class Transaction implements Serializable {

    private int accountNumber;
    private String type;
    private double amount;

    private LocalDateTime dateTime;

    public Transaction(int accountNumber,
                       String type,
                       double amount) {

        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;

        dateTime = LocalDateTime.now();
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public String toString() {

        return accountNumber +
                " | " +
                type +
                " | " +
                amount +
                " | " +
                dateTime;
    }
    public LocalDateTime getDateTime() {
    return dateTime;
}
}