/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject6;

/**
 *
 * @author GT-Tech
 */
public class student {
    private int  stid;
    private String name;
    private double marks;
    
    public student (int stid,String name,double marks){
        this.stid=stid;
        this.marks=marks;
        this.name=name;
     
    }
     public student (int stid,String name){
        this.stid=stid;
        
        this.name=name;
     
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
         public void markssetter(double marks){
            this.marks=marks;
        }
        public double marksgetter(){
            return this.marks;
            
        }
        static double calculateaverege(double[] marks){
            double sum=0;
            for(double m: marks){
                sum+=m;
                
            }
            return sum/marks.length;
        }
        void displaystudentinfo(){
            System.out.println("STUDENT ID"+this.stid);
            System.out.println("STudent name"+this.name);
            System.out.println("Student marks"+this.marks);
            
        }
}
