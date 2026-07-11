/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.transportmanagementsystem;

/**
 *
 * @author GT-Tech
 */

public  abstract class Veichle {
    private String no;
    private String routename;
     private double rate;
   public Veichle(String no,String routename,double rate){
       this.routename=routename;
       this.no=no;
       this.rate=rate;
   }
    public void setveichleno(String no){
        this.no=no;
    }
    public String getvichleno(){
        return this.no;
    }
    
    public void setroutename(String routename){
        this.routename=routename;
    
    }
    public String getroutename(){
        return this.routename;
    }
    public void setrate(double rate){
        this.rate=rate;
    }
    public double getrate(){
        return this.rate;
    }
    
    public  abstract double calculatefarecharges ();
        
    public void displayvichleinformation(String no){
        System.out.println("the veichle number is "+no);
       
    }
    public void displayvichleinformation(String no,String routename){
        System.out.println("the number of the viechle is "+no);
        System.out.println("the name of the veichle is "+routename);
    }
}
