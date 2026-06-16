<%@ page language="java" contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.bank.model.User,java.util.List,java.util.Map,java.util.ArrayList"%>
<%
    User user = (User) session.getAttribute("user");
    if (user == null || !"ADMIN".equals(user.getRole())) {
    	response.sendRedirect(request.getContextPath() + "/login.html");
    	return;
    }
    @SuppressWarnings("unchecked")
    List<Map<String,String>> loans = (List<Map<String,String>>) request.getAttribute("loans");
    if (loans == null) loans = new ArrayList<Map<String,String>>();
%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width,initial-scale=1">
  <title>Loan-Requests &#8212; SecureBank</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<nav class="navbar">
  <div class="logo">&#127970; SecureBank <span class="admin-badge">ADMIN</span></div>
  <div class="nav-links">
    <a href="${pageContext.request.contextPath}/admin/dashboard"    class="btn-nav">Dashboard</a>
    <a href="${pageContext.request.contextPath}/admin/users"        class="btn-nav">Users</a>
    <a href="${pageContext.request.contextPath}/admin/transactions" class="btn-nav">Transactions</a>
    <a href="${pageContext.request.contextPath}/admin/loans"        class="btn-nav">Loans</a>
    <a href="${pageContext.request.contextPath}/logout"             class="btn-nav btn-logout">Logout</a>
  </div>
</nav>
<div class="dashboard-wrap">
  <h2 style="margin-bottom:16px">Loan Requests (<%= loans.size() %>)</h2>
  <div class="card">
    <table class="txn-table">
      <thead>
        <tr><th>ID</th><th>User</th><th>Email</th><th>Type</th><th>Amount</th><th>Status</th><th>Action</th></tr>
      </thead>
      <tbody>
        <% for (Map<String,String> l : loans) {
               String st  = l.get("status");
               String cls = "APPROVED".equals(st) ? "active" : "REJECTED".equals(st) ? "blocked" : "pending";
        %>
        <tr>
          <td><%= l.get("loan_id") %></td>
          <td><%= l.get("full_name") %></td>
          <td><%= l.get("email") %></td>
          <td><%= l.get("loan_type") %></td>
          <td>&#8377; <%= l.get("amount") %></td>
          <td><span class="badge-status <%= cls %>"><%= st %></span></td>
          <td>
            <% if ("PENDING".equals(st)) { %>
            <form action="${pageContext.request.contextPath}/admin/loans" method="post" style="display:inline">
              <input type="hidden" name="loanId" value="<%= l.get("loan_id") %>">
              <input type="hidden" name="status" value="APPROVED">
              <button type="submit" class="btn-action activate">Approve</button>
            </form>
            <form action="${pageContext.request.contextPath}/admin/loans" method="post" style="display:inline">
              <input type="hidden" name="loanId" value="<%= l.get("loan_id") %>">
              <input type="hidden" name="status" value="REJECTED">
              <button type="submit" class="btn-action block">Reject</button>
            </form>
            <% } else { %>&mdash;<% } %>
          </td>
        </tr>
        <% } %>
      </tbody>
    </table>
  </div>
</div>
</body>
</html>

