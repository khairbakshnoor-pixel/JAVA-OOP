/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.foodordering;

/**
 *
 * @author GT-Tech
 */
public abstract class food {
    private String food_name;
    private double price;
    
    public food(String food,double price){
        this.food_name=food;
        this.price=price;
    }
    public void setfood(String food){
        this.food_name=food;
    }
    public String getfood(){
        return this.food_name;
    }
    public void setprice(double price){
        this.price = price;
    }
    public double getprice(){
        return this.price ;
    }
    public abstract void displaydetails();
}
