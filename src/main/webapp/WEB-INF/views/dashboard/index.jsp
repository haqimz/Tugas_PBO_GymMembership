<%-- 
    Document   : index
    Created on : Dec 30, 2026, 1:45:56 PM
    Author     : Safira
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="repository.MemberRepository" %>
<%
    MemberRepository repo = (MemberRepository) application.getAttribute("memberRepository");
    if (repo == null) {
        repo = new MemberRepository();
        application.setAttribute("memberRepository", repo);
    }
%>
<jsp:include page="../common/header.jsp"/>
<div class="ff-card ff-card--wide">
    <h1 class="ff-title">FLEXFIT DASHBOARD</h1>
    <p class="ff-subtitle">Ringkasan keanggotaan, kuota kelas, dan day pass tamu.</p>
    <div class="ff-grid">
        <div class="ff-stat">
            <div class="ff-stat-label">Total Member Aktif</div>
            <div class="ff-stat-value"><%= repo.countMembers() %></div>
        </div>
        <div class="ff-stat">
            <div class="ff-stat-label">Day Pass Tamu</div>
            <div class="ff-stat-value"><%= repo.countGuests() %></div>
        </div>
    </div>
    <div class="ff-grid">
        <a class="ff-btn" style="text-align:center;text-decoration:none;" href="<%= request.getContextPath() %>/membership">Daftar / Upgrade Member</a>
        <a class="ff-btn ff-btn--secondary" style="text-align:center;text-decoration:none;" href="<%= request.getContextPath() %>/membership/status">Cek Status &amp; Kuota</a>
        <a class="ff-btn ff-btn--secondary" style="text-align:center;text-decoration:none;" href="<%= request.getContextPath() %>/guest/pass">Catat Day Pass</a>
    </div>
</div>
<jsp:include page="../common/footer.jsp"/>