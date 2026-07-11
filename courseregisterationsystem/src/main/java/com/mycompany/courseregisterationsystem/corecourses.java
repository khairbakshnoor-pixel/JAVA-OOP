/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.courseregisterationsystem;

/**
 *
 * @author GT-Tech
 */
public class corecourses  extends courses{
    private int totalcourses;
    
    public corecourses(int courseid,String coursename,
            int credithours,int totalcourses){
        super(courseid,coursename,credithours);
        this.totalcourses=totalcourses;
    }
    @Override
    public double calculatefee(){
        return super.getcredithours()*9000;
    }
    @Override
    public void coursedetails(){
        System.out.println("the course name is"+super.getcoursename());
        System.out.println("the course id is "+super.getcourseid());
        System.out.println("the course credit hours is "+super.getcredithours());
        System.out.println("the total core course is "+this.totalcourses);
        System.out.println("the calcualted fee is "+this.calculatefee());
    }
    
}
