/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.q6;
import java.util.Scanner;
/**
 *
 * @author GT-Tech
 */

public class Q6 {

    public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
     ATM a1=new ATM();
     System.out.println("Enter the amount to withdraw");
     double amount =sc.nextDouble();
      
     a1.withdrawal(amount);
        
    }
}
