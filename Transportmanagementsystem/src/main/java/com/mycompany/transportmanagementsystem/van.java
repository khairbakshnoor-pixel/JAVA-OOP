/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.transportmanagementsystem;

/**
 *
 * @author GT-Tech
 */

public class van  extends Veichle{
    
    public  van(String no,String routename,double rate){
        super(no,routename,rate);
        
    }
    @Override
    public double calculatefarecharges(){
        return super.getrate()*10;
    }
    
}
