/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.courseregisterationsystem;

/**
 *
 * @author GT-Tech
 */
public  abstract class courses {
    private int courseid;
    private String coursename;
    private int credithours;
    
    public courses(int courseid,String coursename,int credithours){
        this.courseid=courseid;
        this.coursename=coursename;
        this.credithours=credithours;
    }
    public abstract double calculatefee();
    public abstract void  coursedetails();
    
    public void setcredithours(int hours){
        this.credithours=hours;
    }
    public double getcredithours(){
        return this.credithours;
    }
    public void setcoursename(String name){
        this.coursename=name;
    }
    public String getcoursename(){
        return this.coursename;
    }
    public void setcourseid(int courseid){
        this.courseid=courseid;
    }
    public int getcourseid(){
        return this.courseid;
    }
}
