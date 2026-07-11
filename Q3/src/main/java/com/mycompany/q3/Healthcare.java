/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.q3;

/**
 *
 * @author GT-Tech
 */

public class Healthcare implements prescriptionservice{
    @Override
    public boolean verify(String patientname,String doctorname){
        System.out.println("patient"+patientname+"is verifyied by doctor "+doctorname);
        return true;
    }
    
}
