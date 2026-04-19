package com.mycompany.carrentalsystem;

public class Staff {
    // Fields
    private static int staffCounter = 0;
    private int staffId;
    private String staffName;
    private String staffEmail;
    private String role;
    private StaffStatus status; // Enum: ACTIVE, INACTIVE, etc.

    // Constructor with staffId only
    public Staff(int staffId) {
        this.staffId = staffId;
    }

    // Full constructor with auto-increment ID
    public Staff(String name, String email, String role, StaffStatus status) {
        this.staffId = ++staffCounter;
        this.staffName = name;
        this.staffEmail = email;
        this.role = role;
        this.status = status;
    }

    // Getter for staffId
    public int getStaffID() {
        return staffId;
    }

    // Getter for staffName
    public String getName() {
        return staffName;
    }

    // Setter for staffName
    public void setName(String name) {
        this.staffName = name;
    }

    // Getter for role
    public String getRole() {
        return role;
    }

    // Setter for role
    public void setRole(String role) {
        this.role = role;
    }

    // Optional: Getter and Setter for email and status
    public String getEmail() {
        return staffEmail;
    }

    public void setEmail(String staffEmail) {
        this.staffEmail = staffEmail;
    }

    public StaffStatus getStatus() {
        return status;
    }

    public void setStatus(StaffStatus status) {
        this.status = status;
    }
}




