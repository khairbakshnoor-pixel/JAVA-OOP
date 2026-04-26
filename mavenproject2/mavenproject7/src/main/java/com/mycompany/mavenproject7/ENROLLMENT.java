/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject7;


/**
 *
 * @author GT-Tech
 */
public class ENROLLMENT{
    private int enrollment_id;
    private studentproject student;
    private course course;
  private char grade;
  
  
  public ENROLLMENT(int enrollment_id,studentproject s1,course c1,char grade){
      this.enrollment_id=enrollment_id;
      this.course=c1;
      this.grade=grade;
      this.student=s1;
      
  }
   public void enrollment_idetter(int enrollment_id){
            this.enrollment_id=enrollment_id;
    }
        public int enrollment_idgetter(){
            return this.enrollment_id;
        
    }
      public void studentsetter(studentproject student){
            this.student=student;
    }
        public studentproject studentgetter(){
            return this.student;
        
    }  
        public void courseetter( course courses){
            this.course=courses;
    }
        public course coursegetter(){
            return this.course;
        
    }
         public void gradesetter(char grade){
            this.grade=grade;
            
        }
        public char gradegetter(){
            return this.grade;
            
        }
        void displayenrollmentinfo(){
            System.out.println("ENROLLMENT ID"+this.enrollment_id);
            System.out.println("STUDENT"+this.student);
            System.out.println("COURSE"+this.course);
            System.out.println("GRADE"+this.grade);
            
        }
  }

