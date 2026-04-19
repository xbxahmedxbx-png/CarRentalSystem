package com.mycompany.carrentalsystem;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author CS
 */
public class Customer {

    
    private static int customerCounter = 0;
    private int customerId;
    private String customerName;
    private String customerEmail;

    
    public Customer(int customerId) {
        this.customerId = customerId;
        customerCounter++;
    }

    
    public Customer(String customerName, String customerEmail) {
        customerCounter++;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
    }

    public static int getCustomerCounter() {
        return customerCounter;
    }

   
    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    // Setters
    public void setCustomerName(String name) {
        this.customerName = name;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }
}
