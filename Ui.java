/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vanguard.employee_management;

/**
 *
 * @author dimmo
 */

import java.util.Scanner;


public class Ui {
    private Scanner keyboard = new Scanner(System.in);
    private Database db;
    
    
    private void register(){ //helper method for showMenu
        System.out.print("enter id: ");
        int id = keyboard.nextInt();
        
        System.out.print("enter name: ");
        String name = keyboard.next();
        
        System.out.print("enter dob: ");
        String dob = keyboard.next();
        db.register(id, name, dob);
        
        System.out.println(name + " is successfully registered!"); 
    }
    
    void showMenu(){
        System.out.print("menu 1 for register, 2 for searchById, 3 for quit: ");
        int theNum = keyboard.nextInt();
        
        if(theNum == 1){
            register();
        }else if(theNum == 2){
            System.out.print("enter id: ");
            int id = keyboard.nextInt();
            System.out.println();
            System.out.println(db.seachById(id));
        }else if(theNum == 3){
            System.out.println("Terminating");
            System.exit(0);
        }else{
            System.out.println("oops, try again");
        }
        showMenu();
    }
    
    
    
    Ui(){
        db = new Database();
        System.out.println("Welcome to Generic Employee Registration System");
        System.out.println("-----------------------------------------------");
        
        showMenu();
    }
    
}
