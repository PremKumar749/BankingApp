<%@ page language="java" contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.bank.model.User,com.bank.model.Account,com.bank.model.Transaction,java.util.List,java.util.ArrayList"%>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) { response.sendRedirect("login.html"); return; }
    Account account = (Account) request.getAttribute("account");
    @SuppressWarnings("unchecked")
    List<Transaction> txnList = (List<Transaction>) request.getAttribute("txnList");
    if (txnList == null) txnList = new ArrayList<Transaction>();
%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width,initial-scale=1">
  <title>Statement &#8212; SecureBank</title>
  <link rel="stylesheet" href="css/style.css">
</head>
<body>
<%@ include file="navbar.jsp" %>
<div class="dashboard-wrap">
  <div style="display:flex;justify-content:space-between;align-items:center;margin-bottom:18px;flex-wrap:wrap;gap:10px">
    <h2>Account Statement</h2>
    <button onclick="window.print()" class="print-btn">Print / Save PDF</button>
  </div>

  <div class="card" style="margin-bottom:16px">
    <div style="display:flex;gap:30px;flex-wrap:wrap;font-size:13px">
      <div><b>Name:</b> <%= user.getFullName() %></div>
      <div><b>Account No:</b> <%= account != null ? account.getAccountNo() : "N/A" %></div>
      <div><b>Type:</b> <%= account != null ? account.getAccountType() : "" %></div>
      <div><b>Balance:</b> <span style="color:#1a237e;font-weight:700">&#8377; <%= account != null ? account.getBalance() : "0.00" %></span></div>
    </div>
  </div>

  <div class="card">
    <table class="txn-table">
      <thead>
        <tr>
          <th>#</th>
          <th>Date and Time</th>
          <th>Type</th>
          <th>Amount (&#8377;)</th>
          <th>Balance After</th>
          <th>Description</th>
        </tr>
      </thead>
      <tbody>
        <% if (txnList.isEmpty()) { %>
          <tr><td colspan="6" style="text-align:center;padding:24px;color:#999">No transactions found</td></tr>
        <% } else {
             for (Transaction txn : txnList) {
               boolean credit = "CREDIT".equals(txn.getTxnType());
        %>
        <tr class="<%= credit ? "row-credit" : "row-debit" %>">
          <td><%= txn.getTxnId() %></td>
          <td><%= txn.getTxnDate() %></td>
          <td><span class="badge-type <%= credit ? "badge-credit" : "badge-debit" %>">
            <%= credit ? "CREDIT" : "DEBIT" %></span></td>
          <td><b>&#8377; <%= txn.getAmount() %></b></td>
          <td>&#8377; <%= txn.getBalanceAfter() %></td>
          <td><%= txn.getDescription() != null ? txn.getDescription() : "&mdash;" %></td>
        </tr>
        <% }} %>
      </tbody>
    </table>
  </div>
</div>
</body>
</html>
