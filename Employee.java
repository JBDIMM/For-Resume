/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vanguard.employee_management;

/**
 *
 * @author dimmo
 */
public class Employee {
    //fields
    private String name;
    private int id;
    private String dob;
    
    //methods
    public String toString(){
        String i = "0" + id;
        
        return i + " " + name + " " + dob;
    }
    public int getId(){
        return id;
    }
    
    //constr
    Employee(String name, int id, String dob){
        this.name = name;
        this.id = id;
        this.dob = dob;
    }
    
}//obj class
