/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.foodordering;

/**
 *
 * @author GT-Tech
 */
public class nonveg extends food{
    
    
    public nonveg(String name,double price){
        super(name,price);
    }
    @Override
    public void displaydetails(){
        System.out.println("name "+super.getfood());
        System.out.println("price is "+super.getprice());
        
        
    }
    
}
