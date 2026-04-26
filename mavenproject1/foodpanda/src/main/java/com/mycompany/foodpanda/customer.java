/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.foodpanda;

/**
 *
 * @author GT-Tech
 */
public class customer extends user {
    private String email;
    private int loyalty_points;
    
    void setemail(String email){
        
        if(email!=null && email.contains("@")&& email.contains(".")){
            this.email=email;
        
    }
    else{
    this.email="INVALID";
    
} 
}
   public  void setsetloyaltypoints(int loyaltypoints){
        if(loyaltypoints>=0){
            this.loyalty_points=loyaltypoints;
        }
    }
   void getcustomer(){
       
   }
}
