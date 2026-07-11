/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.q3;
import java.util.ArrayList;
/**
 *
 * @author GT-Tech
 */

public class medicinestore {
    
    ArrayList<medicineclass> med=new ArrayList();
    
    public void addmedicine(medicineclass m){
        med.add(m);
    }
   
    
    public void displaymedicinedetails(){
        for(medicineclass m :med){
            m.displaydetails();
            
        }
    }
}
