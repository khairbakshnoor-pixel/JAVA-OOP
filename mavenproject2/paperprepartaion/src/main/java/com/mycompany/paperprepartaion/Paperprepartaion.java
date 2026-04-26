/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.paperprepartaion;

/**
 *
 * @author GT-Tech
 */
public class Paperprepartaion {

    public static void main(String[] args) {
        library l=new library(23,"king","3d","active");
        l.displayall();
        String status="not active";
        library.staticstatus(l, status);
        
    }
}
