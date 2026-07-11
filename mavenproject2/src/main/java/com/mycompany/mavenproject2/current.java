/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;

/**
 *
 * @author GT-Tech
 */
public class current extends account{
   
    public  current(int number,String name,double amount,double age,int interest){
      super(number,name,amount, age);
    }
     @Override
    public void salary(){
        System.out.println("salary from saving account");
    } 
 
  
}
