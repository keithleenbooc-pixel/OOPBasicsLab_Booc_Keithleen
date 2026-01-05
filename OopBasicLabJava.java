/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.oopbasiclab.java;

/**
 * @author ACER
 */


class Student {
    private String name;
    private int age;
    private double grade;

    public Student(String name, int age, double grade){
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    public String getName(){return name;}
    public void setName(String name){ this.name = name;}
    public int getAge(){return age;}
    public void setAge(int age){ if(age > 0) this.age = age;}
    public double getGrade(){return grade;}
    public void setGrade(double grade){ this.grade = grade;}

    public void displayInfo(){
        System.out.println("Name: "+ name + " | Age: "+ age + " | Grade: "+ grade);                
    }
} 

class Vehicle {
    String brand, model;
    double speed;

    public Vehicle(String brand, String model, double speed) {
        this.brand = brand;
        this.model = model;
        this.speed = speed;
    }

    public void accelerate(double increment) {
        this.speed += increment;
        System.out.println(brand + " accelerated by " + increment + " km/h.");
    }

    public void displayStatus() {
        System.out.println(brand + " " + model + " - Current Speed: " + speed + " km/h");
    }
}

class BankAccount {
    String AccountHolder;
    double balance;

    public BankAccount(String holder, double initialBalance){
        this.AccountHolder = holder;
        this.balance = initialBalance;
    }
    public void deposit(double amount){
        balance += amount;
        System.out.println("Deposited: $" + amount);
    }
    public void withdraw(double amount){
        if (amount <= balance){
            balance -= amount;
            System.out.println("Withdrew: $" + amount);
        } else {
            System.out.println("Insufficient funds!");
        }
    }
    public void displayBalance(){
        System.out.println("Current Balance: $" + balance);
    }
}    

class Circle {
    double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getArea() {
        return Math.PI * Math.pow(radius, 2);
    }

    public double getCircumference() {
        return 2 * Math.PI * radius;
    }

    public void displayDetails() {
        System.out.println("Radius: "+ radius + " | Area: "+ getArea() + "| Circumference: "+ getCircumference());
                          
    }
}

public class OopBasicLabJava {
    public static void main(String[] args) {
        
        
        System.out.println("--- Activity 1: Student ---");
        Student s1 = new Student("Alice", 20, 95.5);
        s1.displayInfo();

        System.out.println("\n--- Activity 3: Vehicle ---");
        Vehicle v1 = new Vehicle("Toyota", "Corolla", 60.0);
        v1.accelerate(20.0);
        v1.displayStatus();

        System.out.println("\n--- Activity 4: Bank Account ---");
        BankAccount account = new BankAccount("John Doe", 500.0);
        account.displayBalance();
        account.deposit(150.0);
        account.withdraw(100.0);
        account.displayBalance();

        System.out.println("\n--- Activity 5: Circle ---");
        Circle myCircle = new Circle(5.0);
        myCircle.displayDetails();
        
    }
}