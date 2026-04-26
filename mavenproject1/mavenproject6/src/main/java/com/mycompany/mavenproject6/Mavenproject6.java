/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject6;

/**
 *
 * @author GT-Tech
 */
public class Mavenproject6 {

    public static void main(String[] args) {
        student s1=new student(5,"khairbakhsh");
        s1.markssetter(50);
        
        double []marks ={56,78,67,89};
        double avg=student.calculateaverege(marks);
        s1.displaystudentinfo();
        System.out.println("avg"+avg);
        
        
    }
}
