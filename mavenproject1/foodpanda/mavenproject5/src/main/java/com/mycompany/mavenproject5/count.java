
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject5;

/**
 *
 * @author GT-Tech
 */

public class count {
    public int count;
    
    public count(int count){
        this.count=count;
    }
    public int increment(){
        
        return this.count++;
            }
    public int decrement(){
        return this.count--;
            }
    
    public int reset(){
        return this.count=0;
    }
}
