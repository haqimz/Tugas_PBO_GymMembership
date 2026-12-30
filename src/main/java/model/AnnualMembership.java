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

public class AnnualMembership extends Membership {
    private double discountPercentage;

    public AnnualMembership(String membershipId, LocalDate startDate, LocalDate expiryDate, double basePrice, double discountPercentage) {
        super(membershipId, startDate, expiryDate, basePrice);
        this.discountPercentage = discountPercentage;
        setPrice(calculateFee());
    }

    @Override
    public double calculateFee() {
        double raw = getPrice() > 0 ? getPrice() : 2400000.0;
        return raw - (raw * (discountPercentage / 100.0));
    }

    public double getDiscountPercentage() { 
        return discountPercentage; 
    }
    
    public void setDiscountPercentage(double discountPercentage) { 
        this.discountPercentage = discountPercentage; 
    }
}