/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.employeemanagementsystem;

/**
 *
 * @author GT-Tech
 */
public class Employee {
    private String name;
    private double salary;
    
    
    public void setname(String name){
        this.name=name;
        
    }
    public String getname(){
        return this.name;
    }
    public void setsalary(double salary){
        this.salary=salary;
    }
    public double getsalary(){
        return this.salary;
    }
    public double calculatebonus(){
        return this.salary*1.20;
    }
}
