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
import java.util.ArrayList;
import java.util.List;

public class Member extends User implements MemberActions {
    private String membershipType;
    private int remainingQuota;
    private Membership membership;
    private final List<String> bookings = new ArrayList<>();
    private final List<String> purchases = new ArrayList<>();

    public Member(String id, String fullName, String username, String email, String phoneNumber,
                  String membershipType, Membership membership, int remainingQuota) {
        super(id, fullName, username, email, phoneNumber, "MEMBER");
        this.membershipType = membershipType;
        this.membership = membership;
        this.remainingQuota = Math.max(0, remainingQuota);
    }

    public void upgradePlan(String newType, Membership newMembership, int addedQuota) {
        this.membershipType = newType;
        this.membership = newMembership;
        this.remainingQuota += Math.max(0, addedQuota);
    }

    public String getMemberDetail() {
        return getFullName() + " [" + getId() + "] - " + membershipType + " (" + checkStatus() + ")";
    }

    @Override
    public void renewMembership(int additionalMonths) {
        if (membership == null) return;
        int months = Math.max(1, additionalMonths);
        LocalDate base = membership.getExpiryDate().isAfter(LocalDate.now())
                ? membership.getExpiryDate()
                : LocalDate.now();
        membership.setExpiryDate(base.plusMonths(months));
        remainingQuota += "MONTHLY".equalsIgnoreCase(membershipType) ? 12 * months : 60 * months;
    }

    @Override
    public String checkStatus() {
        if (membership == null || membership.getExpiryDate() == null) return "INACTIVE";
        return LocalDate.now().isAfter(membership.getExpiryDate()) ? "EXPIRED" : "ACTIVE";
    }

    public boolean hasQuota() { return "ACTIVE".equals(checkStatus()) && remainingQuota > 0; }

    public boolean consumeQuota() {
        if (!hasQuota()) return false;
        remainingQuota--;
        return true;
    }

    public void restoreQuota() { remainingQuota++; }

    public String getMembershipType() { 
        return membershipType; 
    }
    
    public void setMembershipType(String membershipType) { 
        this.membershipType = membershipType; 
    }
    
    public int getRemainingQuota() { 
        return remainingQuota; 
    }
    
    public void setRemainingQuota(int remainingQuota) { 
        this.remainingQuota = remainingQuota; 
    }
    
    public Membership getMembership() { 
        return membership; 
    }
    
    public void setMembership(Membership membership) { 
        this.membership = membership; 
    }
    
    public List<String> getBookings() { 
        return bookings; 
    }
    
    public List<String> getPurchases() { 
        return purchases; 
    }

    @Override
    public String getRole() { return "MEMBER"; }
}
