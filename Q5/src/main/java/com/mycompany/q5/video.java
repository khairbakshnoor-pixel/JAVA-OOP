/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.q5;

/**
 *
 * @author GT-Tech
 */

public class video implements mediaplayer {
    
    private String mediafilename;
    private int mediaid;
    
    public video(String mediafilename,int mediaid){
        this.mediafilename=mediafilename;
        this.mediaid=mediaid;
    }
    public void setid(int id){
        this.mediaid=id;
    }
    public int getid(){
        return mediaid;
    }
    public void setfilename(String filename){
        this.mediafilename=filename;
}
    public String setfilename(){
        return this.mediafilename;
    }
    
    @Override
    public void stop(){
        System.out.println("video is stopped");
    }
    @Override
    public void pause(){
        System.out.println("video is paused"); 
    }
    @Override
    public void play(){
        System.out.println("video is playing");
    }
    
}
