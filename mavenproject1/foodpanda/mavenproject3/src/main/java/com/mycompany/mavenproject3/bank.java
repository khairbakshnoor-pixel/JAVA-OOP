/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject3;

/**
 *
 * @author GT-Tech
 */
//Create a BankAccount class to manage a user's balance safely through encapsulated methods.
//Class Name: BankAccount
//Private Fields:
//○ accountHolder (String)
//○ balance (double)
//Requirements
//● The deposit method should only accept positive amounts.
//● The withdraw method must reject negative amounts and amounts greater than the current
//balance.
public class bank {
    private   String accountholder ;
    private double balance=1000;
    public void setaccountholder(String accountholder){
        this.accountholder=accountholder;
       
    /**
     *
     * @param amount
     * @return
     */
    public  double deposite(double amount){
      if(amount<0){
          System.out.println("amount must be grreater than 0");
          else{
                  
                  }
      
  }
    }
    
}
