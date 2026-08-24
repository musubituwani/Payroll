package com.mycompany.payroll;

import java.util.ArrayList;
import java.util.Scanner;

public class Payroll {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Employee> emps = new ArrayList<>();
    public static void main(String[] args) {
        int choice;
        do{
            System.out.println("1. Add employee");
            System.out.println("2. Delete employee");
            System.out.println("3.Highest earning");
            choice = sc.nextInt();
            switch(choice){
                case 1: 
                    addEmp();
                    break;
                case 2: 
                    delEmp();
                    break;
                case 3:
                    HighSal();
                    break;
            }
        }while(choice!=0);
    }

    private static void addEmp() {
        System.out.println("Enter employee ID:");
        int id = sc.nextInt();
        
        sc.nextLine();
        
        System.out.println("Enter employee name:");
        String name = sc.nextLine();
        
        System.out.println("Enter employee salary:");
        double salary = sc.nextDouble();
        
        Employee emp = new Employee(id, name, salary);
        emps.add(emp);
        System.out.println("Employee added successfully");
        emp.display();
        
    }

    private static void delEmp() {
        boolean found = false;
        if(emps.isEmpty()){
            System.out.println("No employees");
            return;
        }
        System.out.println("Enter employee ID to delete:");
        int id = sc.nextInt();

        for(int i=0; i<emps.size(); i++){
           if(emps.get(i).id == id){
               emps.remove(emps.get(i));
               System.out.println("Employee "+emps.get(i).name+" has been deleted.");
  
           }
        }
        
    }

    private static void HighSal() {
        Employee highest = emps.get(0);
        
        for(int i=0; i<=emps.size(); i++){
            if(emps.get(i).salary > highest.salary){
                highest = emps.get(i);
            }
        }
        highest.display();
    }
}
class Employee{
    int id;
    String name;
    double salary;
    
    Employee(int id, String name, double salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public void display(){
        System.out.println("ID: "+id+" | Name: "+name+" | Salary: "+salary);
    }
}
