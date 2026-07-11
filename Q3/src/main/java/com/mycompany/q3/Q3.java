/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.q3;

/**
 *
 * @author GT-Tech
 */

public class Q3 {

    public static void main(String[] args) {
        
       
      
        prescriptionMedicine m2=new  prescriptionMedicine("brufen",300,8,"2027","sunilkumar");
       m2.displaydetails();
       
     OvertheCounterMedicine m3=new OvertheCounterMedicine("bflame",100,6,"2028");
      m3.displaydetails();
      
     Healthcare h1=new Healthcare();
     
     h1.verify("kb", "faham");
     
     medicinestore m4=new medicinestore();  
     
     m4.addmedicine(m2);
     
     m4.addmedicine(m3);
     
     m4.displaymedicinedetails();
      
    }
    
}
