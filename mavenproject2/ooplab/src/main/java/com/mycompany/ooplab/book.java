/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ooplab;

import java.util.Scanner;

/**
 *
 * @author GT-Tech
 */
//Create a Book class and implement a search feature that looks up a book 
//        by title and returns its details.Class Name: Book
//Private Fields: ○ title (String) ○ author (String) ○ price (double)
//Requirements
//● Take input for 3 books (title, author, price). ● Validate
//: price must be >= 0. ● Prompt user to enter a title to search. 
//● Display the book's author and price if found, otherwise print 'Book not found.
public class book {
    private String title;
    private String author;
    private double price;
    Scanner sc=new Scanner(System.in);
    public void titlesetter(){
        String title;
        System.out.println("enter the book title");
        title=sc.nextLine();
        this.title=title;
        
    }
    public String titlegetter(){
        return this.title;
    }
           public void authorsetter(String author){
        System.out.println("enter the book author");
        author=sc.nextLine();
        this.author=author;
        
    }
    public String authorgetter(){
        
        return this.author;         
    }
        public void pricesetter(){
            double price;
       System.out.println("enter the book price");
        price=sc.nextDouble();
        this.price=price;
        
    }
    public double  pricegetter(){
        return this.price;
        
    }
    
    
    
}
