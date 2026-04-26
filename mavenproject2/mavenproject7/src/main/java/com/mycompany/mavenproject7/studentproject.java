/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject7;

/**
 *
 * @author GT-Tech
 */
public class studentproject {
     private int  stid;
    private String name;
    private int age;
    private char grade;
    
    
    public studentproject(int stid,String name,int age,char grade){
        this.name=name;
        this.stid=stid;
        this.age=age;
        this.grade=grade;
        
    }
     public void stidsetter(int stid){
            this.stid=stid;   
        }
        public int stidgetter(){
            return this.stid;
            
        }
       public void namesetter(String name){
            this.name=name;
            
        }
        public String namegetter(){
            return this.name;
            
        }
         public void nagesetter(int age){
            this.age=age;
            
        }
        public int agegetter(){
            return this.age;
            
            
        }
         public void gradesetter(char grade){
            this.grade=grade;
            
        }
        public char gradegetter(){
            return this.grade;
            
        }
        void displaystudentinfo(){
            System.out.println("STUDENT ID"+this.stid);
            System.out.println("STudent name"+this.name);
            System.out.println("Student age"+this.age);
            System.out.println("STUDENT GRAADE"+this.grade);
            
        }
}
