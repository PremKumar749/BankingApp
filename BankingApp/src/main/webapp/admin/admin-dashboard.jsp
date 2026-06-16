<%@ page language="java" contentType="text/html;charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="com.bank.model.User,java.util.Map,java.util.HashMap"%>
<%
User user = (User) session.getAttribute("user");
if (user == null || !"ADMIN".equals(user.getRole())) {
	response.sendRedirect(request.getContextPath() + "/login.html");
	return;
}
@SuppressWarnings("unchecked")
Map<String, String> stats = (Map<String, String>) request.getAttribute("stats");
if (stats == null)
	stats = new HashMap<String, String>();
%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1">
<title>Admin-Dashboard &#8212; SecureBank</title>
<link rel="stylesheet"href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
	<nav class="navbar">
		<div class="logo">
			&#127970; SecureBank <span class="admin-badge">ADMIN</span>
		</div>
		<div class="nav-links">
			<a href="${pageContext.request.contextPath}/admin/dashboard" class="btn-nav">Dashboard</a> 
			<a href="${pageContext.request.contextPath}/admin/users" class="btn-nav">Users</a> 
			<a href="${pageContext.request.contextPath}/admin/transactions" class="btn-nav">Transactions</a> 
			<a href="${pageContext.request.contextPath}/admin/loans" class="btn-nav">Loans</a>
			<a href="${pageContext.request.contextPath}/logout" class="btn-nav btn-logout">Logout</a>
		</div>
		<div class="nav-user">
			&#128075;
			<%=user.getFullName()%></div>
	</nav>

	<div class="dashboard-wrap">
		<h2 style="margin-bottom: 20px">Admin Overview</h2>
		<div class="stats-grid">
			<div class="stat-card blue">
				<div class="stat-icon">&#128101;</div>
				<div class="stat-val"><%=stats.getOrDefault("totalUsers", "0")%></div>
				<div class="stat-label">Total Users</div>
			</div>
			<div class="stat-card green">
				<div class="stat-icon">&#128179;</div>
				<div class="stat-val"><%=stats.getOrDefault("totalAccounts", "0")%></div>
				<div class="stat-label">Total Accounts</div>
			</div>
			<div class="stat-card purple">
				<div class="stat-icon">&#128260;</div>
				<div class="stat-val"><%=stats.getOrDefault("txnToday", "0")%></div>
				<div class="stat-label">Txns Today</div>
			</div>
			<div class="stat-card amber">
				<div class="stat-icon">&#128176;</div>
				<div class="stat-val">
					&#8377;<%=stats.getOrDefault("depositsToday", "0")%></div>
				<div class="stat-label">Deposits Today</div>
			</div>
			<div class="stat-card teal">
				<div class="stat-icon">&#127970;</div>
				<div class="stat-val">
					&#8377;<%=stats.getOrDefault("totalBalance", "0")%></div>
				<div class="stat-label">Total Bank Balance</div>
			</div>
			<div class="stat-card red">
				<div class="stat-icon">&#128203;</div>
				<div class="stat-val"><%=stats.getOrDefault("pendingLoans", "0")%></div>
				<div class="stat-label">Pending Loans</div>
			</div>
		</div>
		<div class="action-row" style="margin-top: 24px">
			<a href="${pageContext.request.contextPath}/admin/users" class="action-btn">Manage Users</a> 
			<a href="${pageContext.request.contextPath}/admin/transactions" class="action-btn">All Transactions</a> 
			<a href="${pageContext.request.contextPath}/admin/loans" class="action-btn">Loan Requests</a>
		</div>
	</div>
</body>
</html>
