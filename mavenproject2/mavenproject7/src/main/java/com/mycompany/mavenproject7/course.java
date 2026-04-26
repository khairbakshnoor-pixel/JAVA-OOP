/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject7;

/**
 *
 * @author GT-Tech
 */
public class course {
    private int courseeld;
    private String coursename;
    private int credits;
    private String instructor;

    
    public course(int courseeld,String coursename,int credits,String instructor){
        this.courseeld=courseeld;
        this.coursename=coursename;
        this.credits=credits;
        this.instructor=instructor;
        
    /**
     *
    
     */
    
        }
    public void courseeldsetter(int courseeld){
            this.courseeld=courseeld;
    }
        public int courseeldgetter(){
            return this.courseeld;
        
    }
           public void coursenamedsetter(String name){
            this.coursename=name;
    }
        public int  coursenamegetter(){
            return this.courseeld;
        
    }
           public void creditsetter(int credits){
            this.credits=credits;
    }
        public int creditdgetter(){
            return this.credits;
        
    }
           public void instructordetter(String instructor){
            this.instructor=instructor;
    }
        public String instructordgetter(){
            return this.instructor;
        
    }
      void displaycourseinfo(){
            System.out.println("course eld"+this.courseeld);
            System.out.println("COURSE NAME"+this.coursename);
            System.out.println("COURSE CREDITS"+this.credits);
            System.out.println("COURSE INSTRUCTOR"+this.instructor);
            
        }
    
}
