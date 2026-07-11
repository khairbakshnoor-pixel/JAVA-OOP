/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.q6;

/**
 *
 * @author GT-Tech
 */

public class ATM {
    private double balance =50000;
    
    public void  setbalance(double balance){
        this.balance=balance;
    }
    public double getbalance(){
        return this.balance;
    }
    public double withdrawal(double amount){
       
        if(amount<this.balance){
            balance-=amount;
         System.out.println("balance is "+this.balance);
        return this.balance;
       
        }
    else{
       System.out.println("balance is less than the withdrawal amount");
     return this.balance;
}
}
}

