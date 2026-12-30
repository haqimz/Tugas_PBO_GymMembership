<%-- 
    Document   : register
    Created on : Dec 30, 2026, 1:46:20 PM
    Author     : Safira
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<jsp:include page="../common/header.jsp"/>
<div class="ff-card">
    <h1 class="ff-title">JOIN FLEXFIT</h1>
    <p class="ff-subtitle">Create your account and start your fitness journey.</p>
    <form action="<%= request.getContextPath() %>/membership" method="post">
        <input type="hidden" name="action" value="register">
        <div class="ff-group">
            <label class="ff-label" for="fullName">Full Name</label>
            <input class="ff-input" id="fullName" name="fullName" type="text" placeholder="Enter your full name" required>
        </div>
        <div class="ff-group">
            <label class="ff-label" for="username">Username</label>
            <input class="ff-input" id="username" name="username" type="text" placeholder="Create your username" required>
        </div>
        <div class="ff-group">
            <label class="ff-label" for="email">Email</label>
            <input class="ff-input" id="email" name="email" type="email" placeholder="Enter your email" required>
        </div>
        <div class="ff-group">
            <label class="ff-label" for="phoneNumber">Phone Number</label>
            <input class="ff-input" id="phoneNumber" name="phoneNumber" type="text" placeholder="Enter your phone number" required>
        </div>
        <div class="ff-group">
            <label class="ff-label" for="planType">Membership Plan</label>
            <select class="ff-select" id="planType" name="planType">
                <option value="MONTHLY">Monthly Membership (Rp 250.000 / bln)</option>
                <option value="ANNUAL">Annual Membership (Rp 2.400.000 - Diskon)</option>
            </select>
        </div>
        <div class="ff-group">
            <label class="ff-label" for="months">Duration (Months, untuk Monthly)</label>
            <input class="ff-input" id="months" name="months" type="number" min="1" value="1">
        </div>
        <div class="ff-group">
            <label class="ff-label" for="discountPct">Discount % (untuk Annual)</label>
            <input class="ff-input" id="discountPct" name="discountPct" type="number" step="0.5" min="0" max="80" value="15">
        </div>
        <button class="ff-btn" type="submit">CREATE ACCOUNT</button>
    </form>
    <div class="ff-footer-note">
        Already have a membership? <a href="<%= request.getContextPath() %>/membership/status">Check Status</a>
    </div>
</div>
<jsp:include page="../common/footer.jsp"/>
