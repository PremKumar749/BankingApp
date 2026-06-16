<%@ page language="java" contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.bank.model.User,java.util.List,java.util.Map,java.util.ArrayList"%>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) { response.sendRedirect("login.html"); return; }
    @SuppressWarnings("unchecked")
    List<Map<String,String>> list = (List<Map<String,String>>) request.getAttribute("benList");
    if (list == null) list = new ArrayList<Map<String,String>>();
    String msg = request.getParameter("msg");
%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width,initial-scale=1">
  <title>Beneficiaries &#8212; SecureBank</title>
  <link rel="stylesheet" href="css/style.css">
</head>
<body>
<%@ include file="navbar.jsp" %>
<div class="dashboard-wrap">
  <h2 style="margin-bottom:16px">Saved Beneficiaries</h2>
  <% if ("added".equals(msg))   { %><div class="msg-success">Beneficiary added!</div><% } %>
  <% if ("deleted".equals(msg)) { %><div class="msg-success">Beneficiary removed!</div><% } %>

  <div class="g2-profile">
    <div class="card">
      <h3>Add New Beneficiary</h3>
      <form action="beneficiary" method="post">
        <input type="hidden" name="action" value="add">
        <div class="form-group"><label>Full Name</label>
          <input type="text" name="name" placeholder="Beneficiary name" required></div>
        <div class="form-group"><label>Account Number</label>
          <input type="text" name="accountNo" placeholder="Account number" required></div>
        <div class="form-group"><label>Bank Name</label>
          <input type="text" name="bankName" value="SecureBank"></div>
        <button type="submit" class="btn-submit">Add Beneficiary</button>
      </form>
    </div>
    <div class="card">
      <h3>Saved Payees (<%= list.size() %>)</h3>
      <% if (list.isEmpty()) { %>
        <p style="color:#999">No beneficiaries saved yet.</p>
      <% } else {
           for (Map<String,String> b : list) { %>
      <div class="ben-card">
        <div class="ben-info">
          <div class="ben-name"><%= b.get("name") %></div>
          <div class="ben-acc">A/C: <%= b.get("account_no") %> &bull; <%= b.get("bank_name") %></div>
        </div>
        <div class="ben-actions">
          <a href="transfer.html" class="btn-ben-pay">Pay</a>
          <form action="beneficiary" method="post" style="display:inline">
            <input type="hidden" name="action" value="delete">
            <input type="hidden" name="benId" value="<%= b.get("ben_id") %>">
            <button type="submit" class="btn-ben-del"
                    onclick="return confirm('Remove?')">&#10005;</button>
          </form>
        </div>
      </div>
      <% }} %>
    </div>
  </div>
</div>
</body>
</html>
