package com.mycompany.carrentalsystem;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author CS
 */
public class Payment {
    private static int paymentCounter = 0;
    private int paymentId;
    private float amount;
    private Customer customer;
    private String description;
    private String date;
    private PaymentStatus paymentStatus;

    public Payment(int paymentId) {
        this.paymentId = paymentId;
        paymentCounter++;
    }

    public Payment(float amount, Customer customer, String description, String date, PaymentStatus paymentStatus) {
        this.amount = amount;
        this.customer = customer;
        this.description = description;
        this.date = date;
        this.paymentStatus = paymentStatus;
        paymentCounter++;
    }

    public static int getPaymentCounter() {
        return paymentCounter;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public float getAmount() {
        return amount;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getDescription() {
        return description;
    }

    public String getDate() {
        return date;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void setAmount(float amount) {
        this.amount = amount;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
    
    
    
}
