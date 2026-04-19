package com.mycompany.carrentalsystem;


import com.mycompany.carrentalsystem.AssignmentStatus;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author CS
 */
public class Car {
    private static int carCounter = 0;
    private int carId;
    private String brand;
    private String make;
    private int model;
    private String color;
    private float price;
    private Availability availability;
    private AssignmentStatus assignmentStatus;
    private Rental rental;

    public Car(int carId) {
        this.carId = carId;
        carCounter++;
    }

    public Car(String brand, String make, int model, String color, Availability availability, AssignmentStatus assignmentStatus, Rental rental) {
        this.brand = brand;
        this.make = make;
        this.model = model;
        this.color = color;
        this.availability = availability;
        this.assignmentStatus = assignmentStatus;
        this.rental = rental;
        carCounter++;
    }

    
    public static int getCarCounter() {
        return carCounter;
    }

    public int getCarId() {
        return carId;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public int getModel() {
        return model;
    }

    public void setModel(int model) {
        this.model = model;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public Availability getAvailability() {
        return availability;
    }

    public void setAvailability(Availability availability) {
        this.availability = availability;
    }

    public AssignmentStatus getAssignmentStatus() {
        return assignmentStatus;
    }

    public void setAssignmentStatus(AssignmentStatus assignmentStatus) {
        this.assignmentStatus = assignmentStatus;
    }

    public Rental getRental() {
        return rental;
    }

    public void setRental(Rental rental) {
        this.rental = rental;
    }
    
    
    
}
