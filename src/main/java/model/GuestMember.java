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

public class GuestMember extends User {
    private LocalDate dayPassDate;
    private double visitorFee;
    private boolean convertedMember;

    public GuestMember(String id, String fullName, String username, String email, String phoneNumber,
                       LocalDate dayPassDate, double visitorFee) {
        super(id, fullName, username, email, phoneNumber, "GUEST");
        this.dayPassDate = dayPassDate;
        this.visitorFee = visitorFee;
        this.convertedMember = false;
    }

    public Member convertToRegularMember(String memberId, Membership membership, int quota) {
        this.convertedMember = true;
        return new Member(memberId, getFullName(), getUsername(), getEmail(), getPhoneNumber(),
                "MONTHLY", membership, quota);
    }

    public LocalDate getDayPassDate() {
        return dayPassDate;
    }
    
    public void setDayPassDate(LocalDate dayPassDate) {
        this.dayPassDate = dayPassDate;
    }
    
    public double getVisitorFee() {
        return visitorFee;
    }
    
    public void setVisitorFee(double visitorFee) {
        this.visitorFee = visitorFee;
    }
    
    public boolean isConvertedMember() {
        return convertedMember;
    }
    
    public void setConvertedMember(boolean convertedMember) {
        this.convertedMember = convertedMember;
    }

    @Override
    public String getRole() { return "GUEST"; }
}
