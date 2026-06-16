<%@ page language="java" contentType="text/html;charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page
	import="com.bank.model.User,com.bank.model.Account,com.bank.model.Transaction,java.util.List,java.util.ArrayList"%>
<%
User user = (User) session.getAttribute("user");
if (user == null) {
	response.sendRedirect("login.html");
	return;
}
Account account = (Account) request.getAttribute("account");
String upiId = (String) request.getAttribute("upiId");
@SuppressWarnings("unchecked")
List<Transaction> txnList = (List<Transaction>) request.getAttribute("txnList");
if (txnList == null)
	txnList = new ArrayList<Transaction>();
String msg = request.getParameter("msg");
%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1">
<title>Dashboard — SecureBank</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>
	<%@ include file="navbar.jsp"%>
	<div class="dashboard-wrap">

		<%
		if (msg != null) {
		%>
		<div class="msg-success">&#10003; Transaction successful!</div>
		<%
		}
		%>

		<div class="balance-card">
			<p style="opacity: .8; font-size: 14px">Welcome back,</p>
			<h2 style="font-size: 26px; margin: 4px 0 10px"><%=user.getFullName()%></h2>
			<p style="opacity: .75; font-size: 13px">
				Account No: <b><%=account != null ? account.getAccountNo() : "N/A"%></b>
				&nbsp;|&nbsp; Type:
				<%=account != null ? account.getAccountType() : ""%>
			</p>
			<div style="font-size: 13px; margin-top: 10px; opacity: .8">Available
				Balance</div>
			<h1>
				&#8377;
				<%=account != null ? account.getBalance() : "0.00"%></h1>
			<%
			if (upiId != null) {
			%>
			<div style="margin-top: 10px; font-size: 13px; opacity: .8">
				UPI ID: <b><%=upiId%></b>
			</div>
			<%
			}
			%>
		</div>

		<div class="action-row">
			<a href="deposit.html" class="action-btn">&#128176;<br>Deposit
			</a> <a href="withdraw.html" class="action-btn">&#127991;<br>Withdraw
			</a> <a href="transfer.html" class="action-btn">&#128260;<br>Transfer
			</a> <a href="upi.html" class="action-btn">&#128242;<br>UPI Pay
			</a> <a href="balance" class="action-btn">&#128179;<br>Balance
			</a> <a href="statement" class="action-btn">&#128220;<br>Statement
			</a> <a href="beneficiary" class="action-btn">&#128101;<br>Payees
			</a> <a href="loan" class="action-btn">&#127970;<br>Loans
			</a> <a href="notifications" class="action-btn" >🔔<br>Notifications </a>
		</div>

		<div class="card">
			<div
				style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 14px">
				<h3 style="margin: 0">Recent Transactions</h3>
				<a href="transactions"
					style="font-size: 12px; color: #3f51b5; font-weight: 600">View
					All &rarr;</a>
			</div>
			<%
			if (txnList.isEmpty()) {
			%>
			<p style="text-align: center; padding: 20px; color: #999">No
				transactions yet. Make your first deposit!</p>
			<%
			} else {
			%>
			<table class="txn-table">
				<thead>
					<tr>
						<th>Date</th>
						<th>Type</th>
						<th>Amount</th>
						<th>Balance After</th>
						<th>Description</th>
					</tr>
				</thead>
				<tbody>
					<%
					for (Transaction txn : txnList) {
					%>
					<tr
						class="<%="CREDIT".equals(txn.getTxnType()) ? "row-credit" : "row-debit"%>">
						<td><%=txn.getTxnDate()%></td>
						<td><span
							class="badge-type <%="CREDIT".equals(txn.getTxnType()) ? "badge-credit" : "badge-debit"%>">
								<%=txn.getTxnType()%></span></td>
						<td>&#8377; <%=txn.getAmount()%></td>
						<td>&#8377; <%=txn.getBalanceAfter()%></td>
						<td><%=txn.getDescription() != null ? txn.getDescription() : "&mdash;"%></td>
					</tr>
					<%
					}
					%>
				</tbody>
			</table>
			<%
			}
			%>
		</div>
	</div>

</body>
</html>
