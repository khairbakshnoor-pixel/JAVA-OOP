/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.transportmanagementsystem;

/**
 *
 * @author GT-Tech
 */
//Design Java classes for a transport management system
//. Use inheritance to create classes for
//different vehicle types (e.g., Bus, Van) and implement
//method overriding to calculate fare
//charges. Utilize method overloading to display
//vehicle information using either vehicle number
//or route name. Include constructors in the parent
//class and apply encapsulation where
//necessary.

public class Transportmanagementsystem {

    public static void main(String[] args) {
        bus b1= new bus("bt2345","karachi",56.5);
        van v1=new van("kt678","lahore",78.8);
       
        System.out.println("the fare charges of bus are "+b1.calculatefarecharges());
        System.out.println("the fare charges of van are "+v1.calculatefarecharges());
        v1.displayvichleinformation("bt2345", "karachi");
        b1.displayvichleinformation("kt678");
        
    }
}
