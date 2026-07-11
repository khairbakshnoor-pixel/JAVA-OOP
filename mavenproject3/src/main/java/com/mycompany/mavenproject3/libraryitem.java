/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject3;

/**
 *
 * @author GT-Tech
 */
public abstract class  libraryitem {
    private String title;
    private String author;
    
    public void settitle(String title){
        this.title=title;
    }
    public abstract void  setauthor();
    
    public String gettitle(){
        return this.title;
    }
    public String getauthor(){
        return this.author;
    } 
    
}
