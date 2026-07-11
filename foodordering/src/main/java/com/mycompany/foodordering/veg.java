/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.foodordering;

/**
 *
 * @author GT-Tech
 */
public class veg extends food{
    private int quantity;
    
    public veg(String name,double price,int quantity){
        super(name,price);
        this.quantity=quantity;
    }
    public void setquantity(int  quantity){
        this.quantity=quantity;
    }
    public int getquantity(){
        return this.quantity;
    }
    @Override
    public void displaydetails(){
        System.out.println("name is "+super.getfood());
        System.out.println("price is "+super.getprice());
        System.out.println("quantity is "+this.quantity);
    }
    
}
