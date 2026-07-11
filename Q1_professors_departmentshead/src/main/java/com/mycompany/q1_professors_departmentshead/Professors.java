/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.q1_professors_departmentshead;

/**
 *
 * @author GT-Tech
 */

public class Professors {
    private String name;
    private int id;
    private String department;
    
    public Professors(String name,int id,String department){
        this.name=name;
        this.id=id;
        this.department=department;
    }
    public void setname(String name){
        this.name=name;
    }
    public String getname(){
        return this.name;
    }
    public void setid(int id ){
        this.id=id;
    }
    public int getid(){
        return this.id;
    }
    public void setdepartment(String department){
        this.department=department;
    }
    public String getdeparment(){
        return this.department;
    }
    public void displayinfo(){
        
        System.out.println("the name of the professor is:"+this.name);
        System.out.println("id is "+this.id);
        System.out.println("department is"+this.department);
    }
}
