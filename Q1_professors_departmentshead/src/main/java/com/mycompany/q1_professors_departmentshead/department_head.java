/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.q1_professors_departmentshead;

/**
 *
 * @author GT-Tech
 */

public class department_head extends Professors{
    private double budget;
    private String meetings;
    
public department_head(String name ,int id,String department,double budget, String meetings){
            super(name,id,department);
            this.budget=budget;
            this.meetings=meetings;
}
public void setbudget(double budget){
    this.budget=budget;
}
public double getbudget(){
    return this.budget;
}

public void setmeeting(String meeting){
    this.meetings=meeting;
    
}
public String getmeeting(){
    return this.meetings;
}

@Override
public void displayinfo(){
   super.displayinfo();
    System.out.println("the budget"+this.budget);
    System.out.println("the meetings are "+this.meetings);
}
}
