/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.foodordering;
import java.util.ArrayList;
/**
 *
 * @author GT-Tech
 */
public class resturent {
    public ArrayList<food> f1=new ArrayList();
    
    public void additem(food m){
        f1.add(m);
    }
    public void showdetails(){
        for(food m :f1){
            m.displaydetails();
        }
    }
    
}
