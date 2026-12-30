<%-- 
    Document   : error
    Created on : Dec 30, 2026, 1:45:37 PM
    Author     : Safira
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<jsp:include page="header.jsp"/>
<div class="ff-card">
    <h1 class="ff-title">ERROR</h1>
    <p class="ff-subtitle">Terjadi kendala saat memproses permintaan.</p>
    <div class="ff-alert ff-alert--error">
        <%= request.getAttribute("errorMessage") != null ? request.getAttribute("errorMessage") : "Kesalahan tidak diketahui." %>
    </div>
    <a class="ff-btn ff-btn--secondary" style="display:block;text-align:center;text-decoration:none;"
       href="<%= request.getContextPath() %>/membership">Kembali ke Pendaftaran</a>
</div>
<jsp:include page="footer.jsp"/>