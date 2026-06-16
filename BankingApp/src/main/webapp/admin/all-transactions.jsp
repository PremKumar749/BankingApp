<%@ page language="java" contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.bank.model.User,java.util.List,java.util.Map,java.util.ArrayList"%>

<%
User user = null;

if (session != null) {
    user = (User) session.getAttribute("user");
}

if (user == null) {
    response.sendRedirect(request.getContextPath() + "/login.html");
    return;
}

if (user.getRole() == null || !user.getRole().equalsIgnoreCase("ADMIN")) {
    response.sendRedirect(request.getContextPath() + "/dashboard");
    return;
}

    @SuppressWarnings("unchecked")
    List<Map<String,String>> txnList =
        (List<Map<String,String>>) request.getAttribute("txnList");

    if (txnList == null) txnList = new ArrayList<Map<String,String>>();
%>

<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width,initial-scale=1">
  <title>All Transactions — SecureBank</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<nav class="navbar">
  <div class="logo">🏦 SecureBank <span class="admin-badge">ADMIN</span></div>

  <div class="nav-links">
    <a href="${pageContext.request.contextPath}/admin/dashboard">Dashboard</a>
    <a href="${pageContext.request.contextPath}/admin/users">Users</a>
    <a href="${pageContext.request.contextPath}/admin/transactions">Transactions</a>
    <a href="${pageContext.request.contextPath}/admin/loans">Loans</a>
    <a href="${pageContext.request.contextPath}/logout">Logout</a>
  </div>
</nav>

<div class="dashboard-wrap">

  <h2>All Transactions (Last 100)</h2>

  <input type="text" id="s" onkeyup="ft()" placeholder="Search..." class="search-input">

  <div class="card">

    <table class="txn-table" id="t">
      <thead>
        <tr>
          <th>ID</th><th>User</th><th>Account</th><th>Type</th>
          <th>Amount</th><th>Description</th><th>Date</th>
        </tr>
      </thead>

      <tbody>
      <%
        for (Map<String,String> txn : txnList) {
          boolean credit = "CREDIT".equals(txn.get("txn_type"));
      %>
        <tr class="<%= credit ? "row-credit" : "row-debit" %>">
          <td><%= txn.get("txn_id") %></td>
          <td><%= txn.get("full_name") %></td>
          <td><%= txn.get("account_no") %></td>

          <td>
            <span class="<%= credit ? "badge-credit" : "badge-debit" %>">
              <%= txn.get("txn_type") %>
            </span>
          </td>

          <td>₹ <%= txn.get("amount") %></td>
          <td><%= txn.get("description") %></td>
          <td><%= txn.get("txn_date") %></td>
        </tr>
      <%
        }
      %>
      </tbody>
    </table>

  </div>
</div>

<script>
function ft() {
  var q = document.getElementById('s').value.toLowerCase();
  var rows = document.querySelectorAll('#t tbody tr');

  for (var i = 0; i < rows.length; i++) {
    rows[i].style.display =
      rows[i].textContent.toLowerCase().indexOf(q) > -1 ? '' : 'none';
  }
}
</script>

</body>
</html>
