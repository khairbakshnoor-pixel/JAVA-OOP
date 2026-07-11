/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.q3;

/**
 *
 * @author GT-Tech
 */


public class prescriptionMedicine extends medicineclass{
    private String doctorname;
    public prescriptionMedicine(String name,double price,int stock,String expirydate,String doctorname){
        super(name,price,stock,expirydate);
        this.doctorname=doctorname;
    }
    public void setdoctor(String doctor){
        this.doctorname=doctor;
    }
    public String getdoctor(){
        return this.doctorname;
    }
    @Override
    public void displaydetails(){
        System.out.println("the medicine name is "+super.getname());
        System.out.println("the price is "+super.getprice());
        System.out.println("the stock is "+super.getstock());
        System.out.println("the expiry dates is "+super.getexpirydate());
        System.out.println("THE NAME OF THE DOCTOR IS "+this.doctorname);
        
    }
    
}
