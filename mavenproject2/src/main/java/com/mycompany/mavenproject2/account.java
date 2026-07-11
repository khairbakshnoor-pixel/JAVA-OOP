/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;

/**
 *
 * @author GT-Tech
 */

public abstract class account {
    public int number;
    public String name;
    public double amount;
    public double age;
    
    public account(int number,String name,double amount,double age){
        this.number=number;
        this.name=name;
        this.age=age;
        this.amount=amount;
            }
    public account(int number){
        this.number=number;
    }
    public account(String name,int number ,double amount){
        this.amount=amount;
        this.number=number;
        this.name =name;
    }
    public void sound(){
        System.out.println("dog barks");
    }
    public void sound(String a){
        System.out.println("cat barks"+a);
    }
    public int sum(int a ,int b){
        return a+b;
    }
    public double sum(double a ,double b){
     return a+b;
}
    
    
    public void setterage (double age){
        if(age>0){
            this.age=age;
        }
        else{
            System.out.println("enter validage ");
        }
    }
    public double getage(){
        return this.age;
    }
    
    public abstract void  salary();
}

