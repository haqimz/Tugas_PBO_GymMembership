<%-- 
    Document   : header
    Created on : Dec 30, 2026, 1:45:07 PM
    Author     : Safira
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<% String ctx = request.getContextPath(); %>
<!DOCTYPE html>
<html lang="id">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>FLEXFIT — GymFlow</title>
    <link rel="stylesheet" href="<%= ctx %>/assets/css/flexfit.css">
</head>
<body class="flexfit-body">
<nav class="ff-nav">
    <a class="ff-brand" href="<%= ctx %>/WEB-INF/views/dashboard/index.jsp">FLEXFIT</a>
    <div class="ff-links">
        <a href="<%= ctx %>/WEB-INF/views/dashboard/index.jsp">Dashboard</a>
        <a href="<%= ctx %>/membership">Daftar / Perpanjang</a>
        <a href="<%= ctx %>/membership/status">Status &amp; Kuota</a>
        <a href="<%= ctx %>/guest/pass">Day Pass Tamu</a>
    </div>
</nav>
<main class="ff-wrapper">
