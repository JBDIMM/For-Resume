/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vanguard.employee_management;

/**
 *
 * @author dimmo
 */
public class Database {
    //holds an array of employees, and returns them based on their ids
    
    //fields
    private final Employee[] hired;
    
    
    //methods
    public void register(int id, String name, String dob){
        if(id < 10){
            hired[id - 1] = new Employee(name, id, dob);
        }
    }
    public Employee seachById(int id){
        if(id < 10){
            return hired[id - 1];
        }
        return null;
    }
    
    
    //constr

    public Database() {
        hired = new Employee[10];
    }
    
}//obj class
