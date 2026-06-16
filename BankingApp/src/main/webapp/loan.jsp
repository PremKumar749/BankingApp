<%@ page language="java" contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.bank.model.User,com.bank.model.Account,java.util.List,java.util.Map,java.util.ArrayList"%>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) { response.sendRedirect("login.html"); return; }
    Account account = (Account) request.getAttribute("account");
    @SuppressWarnings("unchecked")
    List<Map<String,String>> loans = (List<Map<String,String>>) request.getAttribute("loans");
    if (loans == null) loans = new ArrayList<Map<String,String>>();
    String msg = request.getParameter("msg");
%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width,initial-scale=1">
  <title>Loan Services &#8212; SecureBank</title>
<link rel="stylesheet"href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="navbar.jsp" %>
<div class="dashboard-wrap">
  <h2 style="margin-bottom:16px">Loan Services</h2>
  <% if ("applied".equals(msg)) { %>
    <div class="msg-success">Loan application submitted! We will review within 3-5 days.</div>
  <% } %>
  <div class="g2-profile">
    <div class="card">
      <h3>Apply for Loan</h3>
      <form action="loan" method="post">
        <div class="form-group"><label>Account Number</label>
          <input type="text" name="accountNo"
                 value="<%= account != null ? account.getAccountNo() : "" %>" required></div>
        <div class="form-group"><label>Loan Type</label>
          <select name="loanType" class="select-field">
            <option value="PERSONAL">Personal Loan</option>
            <option value="HOME">Home Loan</option>
            <option value="EDUCATION">Education Loan</option>
            <option value="VEHICLE">Vehicle Loan</option>
          </select></div>
        <div class="form-group"><label>Amount (&#8377;)</label>
          <input type="number" name="amount" placeholder="Minimum 10000" min="10000" required></div>
        <div class="form-group"><label>Purpose</label>
          <textarea name="purpose" rows="3" placeholder="Describe loan purpose"></textarea></div>
        <button type="submit" class="btn-submit">Apply Now</button>
      </form>
    </div>
    <div class="card">
      <h3>My Loan Applications</h3>
      <% if (loans.isEmpty()) { %>
        <p style="color:#999">No loan applications yet.</p>
      <% } else {
           for (Map<String,String> l : loans) {
             String st = l.get("status");
             String cls = "APPROVED".equals(st) ? "active" : "REJECTED".equals(st) ? "blocked" : "pending";
      %>
      <div class="loan-card">
        <div><b><%= l.get("loan_type") %></b> &#8212; &#8377; <%= l.get("amount") %></div>
        <div style="font-size:12px;color:#666;margin-top:3px"><%= l.get("purpose") %></div>
        <div style="margin-top:6px">
          <span class="badge-status <%= cls %>"><%= st %></span>
        </div>
      </div>
      <% }} %>
    </div>
  </div>
</div>
</body>
</html>
