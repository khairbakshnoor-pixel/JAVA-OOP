
package com.mycompany.bank_project;

/**
 *
 * @author GT-Tech
 */
import java.io.Serializable;

public abstract class Account implements Serializable {

    private int accountNumber;
    private String holderName;
    private String phone;
    private String address;
    private int pin;
    private String status;

    protected double balance;

    public Account(int accountNumber,  String holderName,   String phone,String address,  int pin, double balance) {

        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.phone = phone;
        this.address = address;
        this.pin = pin;
        this.balance = balance;

        status = "ACTIVE";
    }


    public int getAccountNumber() {
        return accountNumber;
    }
    public void setaccountholdername(String holdername){
        this.holderName=holdername;
    }

    public String getHolderName() {
        return holderName;
    }
public void setphone(String phonenumber){
    if(phonenumber.matches("\\d{11}")){
    this.phone=phonenumber;
    }
    else{
         throw new IllegalArgumentException("invalid number added");
        
            
            }

}
    public String getPhone() {
        return phone;
    }
    public void setaddress(String address){
        this.address=address;
    }

    public String getAddress() {
        return address;
    }
public void setPin(int pin){

    if(pin>=1000 && pin<=9999){

        this.pin=pin;

    }else{

        throw new IllegalArgumentException(
                "PIN must be 4 digits");
    }
}
    public int getPin() {
        return pin;
    }

    public double getBalance() {
        return balance;
    }

    public String getStatus() {
        return status;
    }

    public void blockAccount() {
        status = "BLOCKED";
    }

    public void unblockAccount() {
        status = "ACTIVE";
    }

    public boolean verifyPin(int enteredPin) {

        return pin == enteredPin;
    }

    public void deposit(double amount) {

        if(amount <= 0) {

            throw new IllegalArgumentException("Amount must be greater than 0");
        }

        balance += amount;
    }

    public boolean withdraw(double amount) {

        if(amount <= 0) {

            throw new IllegalArgumentException("Amount must be greater than 0");
        }
        if(amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
    public abstract void display();
}
//