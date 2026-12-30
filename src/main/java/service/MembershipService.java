/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

/**
 *
 * @author Safira
 */
import java.time.LocalDate;
import java.util.UUID;
import model.AnnualMembership;
import model.GuestMember;
import model.Member;
import model.Membership;
import model.MonthlyMembership;
import repository.MemberRepository;

public class MembershipService {
    private final MemberRepository repository;

    public MembershipService(MemberRepository repository) {
        this.repository = repository;
    }

    public Member registerMembership(String fullName, String username, String email, String phoneNumber,
                                     String planType, int months, double discountPct) {
        LocalDate start = LocalDate.now();
        String msId = "MS-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        String memberId = "MBR-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();

        Membership ms;
        int quota;
        if ("ANNUAL".equalsIgnoreCase(planType)) {
            ms = new AnnualMembership(msId, start, start.plusYears(1), 2400000.0, discountPct);
            quota = 120;
        } else {
            int dur = Math.max(1, months);
            ms = new MonthlyMembership(msId, start, start.plusMonths(dur), 250000.0 * dur, 12 * dur);
            quota = 12 * dur;
        }

        Member member = new Member(memberId, fullName, username, email, phoneNumber,
                planType.toUpperCase(), ms, quota);
        repository.saveMember(member);
        return member;
    }

    public Member renewMembership(String memberId, int additionalMonths) {
        Member member = repository.findByMemberId(memberId);
        if (member == null) return null;
        member.renewMembership(additionalMonths);
        repository.updateMembership(memberId, member.getMembership());
        return member;
    }

    public Member upgradePlan(String memberId, String targetPlan, double discountPct) {
        Member member = repository.findByMemberId(memberId);
        if (member == null) return null;

        LocalDate start = LocalDate.now();
        String msId = "MS-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();

        if ("ANNUAL".equalsIgnoreCase(targetPlan)) {
            Membership annual = new AnnualMembership(msId, start, start.plusYears(1), 2400000.0, discountPct);
            member.upgradePlan("ANNUAL", annual, 120);
        } else {
            Membership monthly = new MonthlyMembership(msId, start, start.plusMonths(1), 250000.0, 12);
            member.upgradePlan("MONTHLY", monthly, 12);
        }
        repository.updateMembership(memberId, member.getMembership());
        return member;
    }

    public GuestMember createGuestPass(String fullName, String email, String phoneNumber, double visitorFee) {
        String guestId = "GST-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        String username = "guest_" + guestId.toLowerCase();
        GuestMember guest = new GuestMember(guestId, fullName, username, email, phoneNumber, LocalDate.now(), visitorFee);
        repository.saveGuest(guest);
        return guest;
    }

    public Member convertGuestToMember(String guestId) {
        GuestMember guest = repository.findGuestById(guestId);
        if (guest == null) return null;

        LocalDate start = LocalDate.now();
        String msId = "MS-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        Membership monthly = new MonthlyMembership(msId, start, start.plusMonths(1), 250000.0, 12);
        String memberId = "MBR-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();

        Member member = guest.convertToRegularMember(memberId, monthly, 12);
        repository.saveMember(member);
        return member;
    }
}
