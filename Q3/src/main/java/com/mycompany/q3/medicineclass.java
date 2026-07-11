/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.q3;

/**
 *
 * @author GT-Tech
 */

public abstract  class medicineclass {
    private String medicine_name;
    private double price;
    private int stock;
    private String expirydate;
    
public medicineclass(String medicine_name
        ,double price
     ,int stock
    ,String expirydate){
   this.medicine_name=medicine_name;
   this.expirydate=expirydate;
   this.price=price;
   this.stock=stock;
}
public void setname(String name){
    this.medicine_name=name;
}
public String getname(){
    return this.medicine_name;
}
public void setprice(double price){
    this.price=price;
}
public double getprice(){
    return this.price;
}
public void setstock(int stock){
    this.stock=stock;
}
public int getstock(){
    return this.stock;
}
    public void setexpirydate(String expirydate){
     this.expirydate=expirydate;   
        
    }
    public String getexpirydate(){
        return this.expirydate;
    }
    public  abstract void displaydetails();
    
    
    
    
}
