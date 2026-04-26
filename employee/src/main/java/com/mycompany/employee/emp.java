/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.employee;

/**
 *
 * @author GT-Tech
 */
public class emp {
   public String name;
   private double salary;
   private int experience;
   
   void setsalary(double salary){
       if(salary>0){
           this.salary=salary;
       }
       else{
           this.salary=0;
       }
   
    
}
   
}
