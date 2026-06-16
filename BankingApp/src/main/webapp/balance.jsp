<%@ page language="java" contentType="text/html;charset=UTF-8"%>
<%@ page import="com.bank.model.*"%>
<%
User user = (User) session.getAttribute("user");
if (user == null) {
	response.sendRedirect("login.html");
	return;
}
Account account = (Account) request.getAttribute("account");
String upiId = (String) request.getAttribute("upiId");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Balance - SecureBank</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>
	<%@ include file="navbar.jsp"%>
	<div class="dashboard-wrap">
		<h2 style="margin-bottom: 20px">💳 Account Balance</h2>

		<div class="balance-card">
			<p style="font-size: 14px; opacity: .85">Account Holder</p>
			<h2 style="font-size: 26px; margin: 6px 0"><%=user.getFullName()%></h2>
			<p style="opacity: .8">
				Account No: <b><%=account != null ? account.getAccountNo() : "N/A"%></b>
			</p>
			<p style="opacity: .8">
				Type:
				<%=account != null ? account.getAccountType() : ""%></p>
			<div style="margin: 20px 0 10px; font-size: 14px; opacity: .8">Available
				Balance</div>
			<div style="font-size: 52px; font-weight: 700">
				₹&nbsp;<%=account != null ? account.getBalance() : "0.00"%>
			</div>
			<div style="margin-top: 16px; font-size: 13px; opacity: .75">
				UPI ID: <b><%=upiId != null ? upiId : "Not set"%></b>
			</div>
		</div>

		<div class="action-row">
			<a href="deposit.html" class="action-btn">💰 Deposit</a> <a
				href="withdraw.html" class="action-btn">🏧 Withdraw</a> <a
				href="transfer.html" class="action-btn">🔄 Transfer</a> <a
				href="upi.html" class="action-btn">📲 UPI Pay</a> <a
				href="statement" class="action-btn">📜 Statement</a> <a
				href="dashboard" class="action-btn">🏠 Home</a>
		</div>
	</div>
</body>
</html>