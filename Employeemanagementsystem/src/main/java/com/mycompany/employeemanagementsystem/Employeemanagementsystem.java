/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.employeemanagementsystem;

/**
 *
 * @author GT-Tech
 */
public class Employeemanagementsystem {

    public static void main(String[] args) {

        Employee m1= new Employee();
        Manager m2=new Manager();
        Developer d3=new Developer();
        m1.setname("FAHAM");
        System.out.println("EMPLOYEE NAME IS"+m1.getname());
        m2.setname("KB");
        System.out.println("MANAGER NAME IS "+m2.getname());
        d3.setname("abd");
        m1.setsalary(20000);
        m2.setsalary(30000);
        d3.setsalary(25000);
        m1.getsalary();
        m2.getsalary();
        d3.getsalary();
        System.out.println("Devloper name is"+d3.getname());
        System.out.println("the salary of employee      "+m1.calculatebonus());
        System.out.println("SALARY OF MANAGER IS  "+m2.calculatebonus());
        System.out.println("SALARY OF  DEVELOPER IS "+d3.calculatebonus());
        
    }
}
