/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.foodpanda;

/**
 *
 * @author GT-Tech
 */
public class user {
    private String username;
    private String phone;
    
    void setname(String name){
        if(name!=null && !name.isEmpty()){
            this.username=name.trim().toLowerCase();
        }
            else{
                    this.username="unknown";
        }  
    }
  
    void setphone(String phone){
        if(phone!=null && phone.matches("\\d{11}")){
            this.phone=phone;
        }
        else{
        this.phone="INVALID";
        }
        
    }
    public String  getphone(){
        return this.phone;
    }
    public String displayname(){
        if(username!=null&& username.isEmpty())return "";
        return username.substring(0,1).toUpperCase()+username.substring(1);
        
    }
    
}
