/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;

/**
 *
 * @author GT-Tech
 */
public class saving extends account{
  public int interest;
  
  public  saving(int number,String name,double amount,double age,int interest){
      super(number,name,amount, age);
      this.interest=interest;
  }
      @Override
    public void salary(){
        System.out.println("salary from saving account");
    } 
 
    
public int sound(int a ){
    System.out.println("cat barks ");
    a=5;
    return a;
}

    
}
