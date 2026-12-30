<%-- 
    Document   : dayPass
    Created on : Dec 30, 2026, 1:46:45 PM
    Author     : Safira
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, model.GuestMember" %>
<%
    List<GuestMember> guests = (List<GuestMember>) request.getAttribute("guests");
    String success = (String) request.getAttribute("successMessage");
%>
<jsp:include page="../common/header.jsp"/>
<div class="ff-card ff-card--wide">
    <h1 class="ff-title">GUEST DAY PASS</h1>
    <p class="ff-subtitle">Catat kunjungan harian tamu dan konversi menjadi member reguler.</p>
    <% if (success != null) { %>
        <div class="ff-alert ff-alert--success"><%= success %></div>
    <% } %>
    <form action="<%= request.getContextPath() %>/guest/pass" method="post" class="ff-grid">
        <div class="ff-group"><label class="ff-label" for="fullName">Full Name</label><input class="ff-input" id="fullName" name="fullName" type="text" required></div>
        <div class="ff-group"><label class="ff-label" for="email">Email</label><input class="ff-input" id="email" name="email" type="email" required></div>
        <div class="ff-group"><label class="ff-label" for="phoneNumber">Phone Number</label><input class="ff-input" id="phoneNumber" name="phoneNumber" type="text" required></div>
        <div class="ff-group"><label class="ff-label" for="visitorFee">Visitor Fee (Rp)</label><input class="ff-input" id="visitorFee" name="visitorFee" type="number" value="50000"></div>
        <button class="ff-btn" style="grid-column:1/-1;" type="submit">CATAT DAY PASS</button>
    </form>
    <% if (guests != null && !guests.isEmpty()) { %>
        <table class="ff-table">
            <thead><tr><th>ID Tamu</th><th>Nama</th><th>Tanggal</th><th>Biaya</th><th>Status</th><th>Aksi</th></tr></thead>
            <tbody>
            <% for (GuestMember g : guests) { %>
                <tr>
                    <td><%= g.getId() %></td>
                    <td><%= g.getFullName() %></td>
                    <td><%= g.getDayPassDate() %></td>
                    <td>Rp <%= String.format("%,.0f", g.getVisitorFee()) %></td>
                    <td><%= g.isConvertedMember() ? "CONVERTED" : "GUEST" %></td>
                    <td>
                        <% if (!g.isConvertedMember()) { %>
                            <form action="<%= request.getContextPath() %>/guest/pass" method="post" style="margin:0;">
                                <input type="hidden" name="action" value="convert">
                                <input type="hidden" name="guestId" value="<%= g.getId() %>">
                                <button class="ff-btn" style="width:auto;padding:7px 12px;margin:0;" type="submit">Konversi ke Member</button>
                            </form>
                        <% } else { %>-<% } %>
                    </td>
                </tr>
            <% } %>
            </tbody>
        </table>
    <% } %>
</div>
<jsp:include page="../common/footer.jsp"/>