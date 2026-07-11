/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.q5;

/**
 *
 * @author GT-Tech
 */

public class Q5 {

    public static void main(String[] args) {
        audio a1=new audio("myaudio",4);
        video v1=new video("myvideo",5);
        a1.pause();
        a1.play();
        a1.stop();
        a1.play("polymorrphism ");
        a1.play("polymorphism2", 0);
        v1.pause();
        v1.play();
        v1.stop();
    }
}
