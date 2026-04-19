
package com.mycompany.carrentalsystem;
import java.util.ArrayList;
import java.util.List;
public class Admin {
    private int staffID;
    private ArrayList<Payment> paymentList;
    private Customer customer;
    private ArrayList<Car> allCars;

    // Constructor
    public Admin(int staffID) {
        this.staffID = staffID;
        this.paymentList = new ArrayList<>();
        this.allCars = new ArrayList<>();
    }

    // Ban a user (customer)
    public void banUser(Customer customer) {
        customer.setBanned(true); // Assuming Customer class has a banned flag
        System.out.println("User " + customer.getName() + " has been banned.");
    }

    // Match search criteria for a car
    public boolean matchSearchCriteria(String brand, String make, String model, float price) {
        for (Car car : allCars) {
            // Check if the car matches the search criteria
            if (car.getBrand().equalsIgnoreCase(brand) &&
                car.getMake().equalsIgnoreCase(make) &&
                car.getModel() == model && car.getPricePerDay() <= price) {
                return true; // Match found
            }
        }
        return false; // No match found
    }

    // Getter and Setter for allCars
    public ArrayList<Car> getAllCars() {
        return allCars;
    }

    public void setAllCars(ArrayList<Car> allCars) {
        this.allCars = allCars;
    }

    // Getter and Setter for Payment List
    public ArrayList<Payment> getPaymentList() {
        return paymentList;
    }

    public void setPaymentList(ArrayList<Payment> paymentList) {
        this.paymentList = paymentList;
    }

    // Getter for staffID
    public int getStaffID() {
        return staffID;
    }

    public void setStaffID(int staffID) {
        this.staffID = staffID;
    }

    // Getter and Setter for customer
    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}
