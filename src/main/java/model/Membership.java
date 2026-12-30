/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Safira
 */

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public abstract class Membership {
    private String membershipId;
    private LocalDate startDate;
    private LocalDate expiryDate;
    private double price;

    public Membership(String membershipId, LocalDate startDate, LocalDate expiryDate, double price) {
        this.membershipId = membershipId;
        this.startDate = startDate;
        this.expiryDate = expiryDate;
        this.price = price;
    }

    public long calculateDuration() {
        if (startDate == null || expiryDate == null) return 0;
        return ChronoUnit.DAYS.between(startDate, expiryDate);
    }

    public abstract double calculateFee();

    public String getMembershipDetails() {
        return membershipId + " (" + startDate + " s/d " + expiryDate + ", Rp " + String.format("%,.0f", price) + ")";
    }

    public String getMembershipId() {
        return membershipId;
    }
    
    public void setMembershipId(String membershipId) {
        this.membershipId = membershipId;
    }
    
    public LocalDate getStartDate() {
        return startDate; 
    }
    
    public void setStartDate(LocalDate startDate) { 
        this.startDate = startDate; 
    }
    
    public LocalDate getExpiryDate() { 
        return expiryDate; 
    }
    
    public void setExpiryDate(LocalDate expiryDate) { 
        this.expiryDate = expiryDate; 
    }
    
    public double getPrice() { 
        return price; 
    }
    
    public void setPrice(double price) { 
        this.price = price; 
    }
}