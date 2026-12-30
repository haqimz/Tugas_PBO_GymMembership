<%-- 
    Document   : status
    Created on : Dec 30, 2026, 1:46:26 PM
    Author     : Safira
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, model.Member" %>
<%
    Member m = (Member) request.getAttribute("member");
    List<Member> members = (List<Member>) request.getAttribute("members");
    String success = (String) request.getAttribute("successMessage");
%>
<jsp:include page="../common/header.jsp"/>
<div class="ff-card ff-card--wide">
    <h1 class="ff-title">MEMBERSHIP STATUS</h1>
    <p class="ff-subtitle">Cek masa berlaku, sisa kuota, perpanjangan, dan upgrade paket.</p>
    <% if (success != null) { %>
        <div class="ff-alert ff-alert--success"><%= success %></div>
    <% } %>
    <form action="<%= request.getContextPath() %>/membership/status" method="get" class="ff-group">
        <label class="ff-label" for="memberId">Pilih / Cari ID Member</label>
        <div style="display:flex;gap:10px;">
            <input class="ff-input" id="memberId" name="memberId" type="text" placeholder="Contoh: MBR-A1B2C3"
                   value="<%= m != null ? m.getId() : "" %>">
            <button class="ff-btn" style="width:auto;margin-top:0;" type="submit">Cek</button>
        </div>
    </form>
    <% if (m != null) { %>
        <div class="ff-grid">
            <div class="ff-stat"><div class="ff-stat-label">Member</div><div class="ff-stat-value"><%= m.getFullName() %></div></div>
            <div class="ff-stat"><div class="ff-stat-label">Status</div><div class="ff-stat-value"><%= m.checkStatus() %></div></div>
            <div class="ff-stat"><div class="ff-stat-label">Sisa Kuota</div><div class="ff-stat-value"><%= m.getRemainingQuota() %></div></div>
            <div class="ff-stat"><div class="ff-stat-label">Masa Berlaku s/d</div><div class="ff-stat-value"><%= m.getMembership() != null ? m.getMembership().getExpiryDate() : "-" %></div></div>
        </div>
        <div class="ff-grid">
            <form action="<%= request.getContextPath() %>/membership" method="post" class="ff-stat">
                <input type="hidden" name="action" value="renew">
                <input type="hidden" name="memberId" value="<%= m.getId() %>">
                <label class="ff-label">Perpanjang (Bulan)</label>
                <input class="ff-input" type="number" name="months" min="1" value="1">
                <button class="ff-btn" type="submit">Renew Membership</button>
            </form>
            <form action="<%= request.getContextPath() %>/membership" method="post" class="ff-stat">
                <input type="hidden" name="action" value="upgrade">
                <input type="hidden" name="memberId" value="<%= m.getId() %>">
                <label class="ff-label">Upgrade Paket</label>
                <select class="ff-select" name="targetPlan">
                    <option value="ANNUAL">Annual Plan</option>
                    <option value="MONTHLY">Monthly Plan</option>
                </select>
                <button class="ff-btn" type="submit">Upgrade Plan</button>
            </form>
        </div>
    <% } %>
    <% if (members != null && !members.isEmpty()) { %>
        <table class="ff-table">
            <thead><tr><th>ID</th><th>Nama</th><th>Tipe</th><th>Status</th><th>Kuota</th></tr></thead>
            <tbody>
            <% for (Member item : members) { %>
                <tr>
                    <td><a style="color:#f5b82e;" href="<%= request.getContextPath() %>/membership/status?memberId=<%= item.getId() %>"><%= item.getId() %></a></td>
                    <td><%= item.getFullName() %></td>
                    <td><%= item.getMembershipType() %></td>
                    <td><%= item.checkStatus() %></td>
                    <td><%= item.getRemainingQuota() %></td>
                </tr>
            <% } %>
            </tbody>
        </table>
    <% } %>
</div>
<jsp:include page="../common/footer.jsp"/>