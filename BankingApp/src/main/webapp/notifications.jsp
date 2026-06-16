<%@ page language="java" contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*,com.bank.model.Notification"%>

<%

@SuppressWarnings("unchecked")
List<Notification> list =
(List<Notification>) request.getAttribute("list");
if(list == null){
    list = new ArrayList<>();
}
%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Notifications - SecureBank</title>

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">

<style>

.notification-box{
    background:#fff;
    padding:18px;
    border-radius:10px;
    margin-bottom:15px;
    box-shadow:0 2px 10px rgba(0,0,0,0.08);
    border-left:5px solid #2563eb;
}

.notification-msg{
    font-size:16px;
    font-weight:500;
    margin-bottom:8px;
}

.notification-time{
    color:gray;
    font-size:13px;
}

.page-wrap{
    width:90%;
    max-width:900px;
    margin:30px auto;
}

.page-title{
    margin-bottom:20px;
}

.empty{
    background:#fff;
    padding:20px;
    border-radius:10px;
    text-align:center;
}

</style>

</head>

<body>

<nav class="navbar">

    <div class="logo">🏦 SecureBank</div>

    <div class="nav-links">
        <a href="dashboard" class="btn-nav">Dashboard</a>
        <a href="notifications" class="btn-nav">Notifications</a>
        <a href="logout" class="btn-nav btn-logout">Logout</a>
    </div>

</nav>

<div class="page-wrap">

<h2 class="page-title">🔔 Notifications</h2>

<% if(list.isEmpty()) { %>

<div class="empty">
    No Notifications Available
</div>

<% } %>

<% for(Notification n : list){ %>

<div class="notification-box">

    <div class="notification-msg">
        <%= n.getMessage() %>
    </div>

    <div class="notification-time">
        <%= n.getCreatedAt() %>
    </div>

</div>

<% } %>

</div>

</body>
</html>