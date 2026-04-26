/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.paperprepartaion;

/**
 *
 * @author GT-Tech
 * Create a class libraryitem 
Attributes are 
Itemid 
Itemname 
Itemtype 
Itemstatus 

Encapsulation: for attributes 
Make setters and getters
Create 2 contractors 
1st has all attributes as parameter and 2nd has only 2 parameters itemid and itemname 

Static method to change the status of item (Available/not Available)

Non static method for display all items detail
 */
public class library {
    private int Itemid ;
private String Itemname ;
private String Itemtype ;
private String Itemstatus;

public library (int itemid,String itemname,String itemtype,String itemstatus){
    this.Itemid=itemid;
    this.Itemname=itemname;
    this.Itemtype=itemtype;
    this.Itemstatus=itemstatus;
    
}
public library (int itemid,String itemname){
    this.Itemid=itemid;
    this.Itemname=itemname;
    this.Itemtype="unknown";
    this.Itemstatus="avalable";
}
public void itemidsetter(int itemid){
    this.Itemid=itemid;
}
public int itemidgetter(){
    return this.Itemid;
}
public void itemnaemsetter(String itemname){
    this.Itemname=itemname;
}
public String itemnamegetter(){
    return this.Itemname;
}
public void itemtypesetter(String itemtype){
    this.Itemtype=itemtype;
}
public String  itemstypegetter(){
    return this.Itemtype;
}
public void itemstatussetter(String itemstatus){
    this.Itemstatus=itemstatus;
}
public String itemstatusgetter(){
    return this.Itemstatus;
}
public static void staticstatus(library i,String status){
    i.Itemstatus=status;
}
void displayall(){
     System.out.println("item name"+this.Itemname);
            System.out.println("itemid"+this.Itemid);
            System.out.println("itemtype"+this.Itemtype);
            System.out.println("itemstatus"+this.Itemstatus);
}
}