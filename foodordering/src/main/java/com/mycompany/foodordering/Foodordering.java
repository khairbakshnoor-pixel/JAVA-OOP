/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.foodordering;

/**
 *
 * @author GT-Tech
 */
public class Foodordering {

    public static void main(String[] args) {
       
        veg v1=new veg("burger",600,2);
        nonveg n1=new nonveg("pizza ",1000.6);
        
        resturent r1=new resturent();
        r1.additem(n1);
        r1.additem(v1);
        r1.showdetails();
        
    }
}
