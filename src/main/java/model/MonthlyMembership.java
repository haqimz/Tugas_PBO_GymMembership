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

public class MonthlyMembership extends Membership {
    private int monthlyQuota;

    public MonthlyMembership(String membershipId, LocalDate startDate, LocalDate expiryDate, double basePrice, int monthlyQuota) {
        super(membershipId, startDate, expiryDate, basePrice);
        this.monthlyQuota = monthlyQuota;
        setPrice(calculateFee());
    }

    @Override
    public double calculateFee() {
        return getPrice() > 0 ? getPrice() : 250000.0;
    }

    public int getMonthlyQuota() { return monthlyQuota; }
    public void setMonthlyQuota(int monthlyQuota) { this.monthlyQuota = monthlyQuota; }
}
