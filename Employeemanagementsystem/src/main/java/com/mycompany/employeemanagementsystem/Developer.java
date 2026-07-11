/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.employeemanagementsystem;

/**
 *
 * @author GT-Tech
 */
public class Developer extends Employee{
    
    
    @Override
    public double calculatebonus(){
        return getsalary()*1.5;
    }
}
