/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

/**
 *
 * @author Safira
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.GuestMember;
import model.Member;
import model.Membership;

public class MemberRepository {
    private final List<Member> members = new ArrayList<>();
    private final List<Membership> memberships = new ArrayList<>();
    private final List<GuestMember> guests = new ArrayList<>();

    public void saveMember(Member member) {
        if (member == null) return;
        Member existing = findByMemberId(member.getId());
        if (existing != null) members.remove(existing);
        members.add(member);
        if (member.getMembership() != null && !memberships.contains(member.getMembership())) {
            memberships.add(member.getMembership());
        }
    }

    public Member findByMemberId(String memberId) {
        if (memberId == null) return null;
        for (Member m : members) {
            if (memberId.equalsIgnoreCase(m.getId()) || memberId.equalsIgnoreCase(m.getUsername())) {
                return m;
            }
        }
        return null;
    }

    public void updateMembership(String memberId, Membership updated) {
        Member m = findByMemberId(memberId);
        if (m != null) {
            m.setMembership(updated);
            if (updated != null && !memberships.contains(updated)) memberships.add(updated);
        }
    }

    public void saveGuest(GuestMember guest) {
        if (guest != null) guests.add(guest);
    }

    public GuestMember findGuestById(String guestId) {
        if (guestId == null) return null;
        for (GuestMember g : guests) {
            if (guestId.equalsIgnoreCase(g.getId())) return g;
        }
        return null;
    }

    public List<Member> findAllMembers() { 
        return Collections.unmodifiableList(members); 
    }
    
    public List<GuestMember> findAllGuests() { 
        return Collections.unmodifiableList(guests); 
    }
    
    public int countMembers() { 
        return members.size(); 
    }
    
    public int countGuests() { 
        return guests.size(); 
    }
}