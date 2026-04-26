/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject7;

/**
 *
 * @author GT-Tech
 */
public class Mavenproject7 {

    public static void main(String[] args) {
       studentproject s1=new studentproject(2512113,"khairbakhsh",20,'A');
       course c1=new course(5,"OOPS",3,"AYESHA");
       ENROLLMENT e1=new ENROLLMENT(2313,s1,c1,'b');
       s1.displaystudentinfo();
       c1.displaycourseinfo();
       e1.displayenrollmentinfo();
       
    }
}
