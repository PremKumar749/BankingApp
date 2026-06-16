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
    List<Map<String,String>> users =
        (List<Map<String,String>>) request.getAttribute("users");

    if (users == null) users = new ArrayList<Map<String,String>>();
%>

<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width,initial-scale=1">
  <title>Manage Users — SecureBank</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<nav class="navbar">
  <div class="logo">🏦 SecureBank <span class="admin-badge">ADMIN</span></div>

  <div class="nav-links">
    <a href="${pageContext.request.contextPath}/admin/dashboard" class="btn-nav">Dashboard</a>
    <a href="${pageContext.request.contextPath}/admin/users" class="btn-nav">Users</a>
    <a href="${pageContext.request.contextPath}/admin/transactions" class="btn-nav">Transactions</a>
    <a href="${pageContext.request.contextPath}/admin/loans" class="btn-nav">Loans</a>
    <a href="${pageContext.request.contextPath}/logout" class="btn-nav btn-logout">Logout</a>
  </div>
</nav>

<div class="dashboard-wrap">

  <h2>All Users (<%= users.size() %>)</h2>

  <input type="text" id="searchBox" onkeyup="filterTable()"
         placeholder="Search..." class="search-input">

  <div class="card">
    <table class="txn-table" id="userTable">
      <thead>
        <tr>
          <th>#</th><th>Name</th><th>Email</th><th>Phone</th>
          <th>Account</th><th>Balance</th><th>Status</th><th>Action</th>
        </tr>
      </thead>

      <tbody>
      <%
        for (Map<String,String> u : users) {
      %>
        <tr>
          <td><%= u.get("user_id") %></td>
          <td><%= u.get("full_name") %></td>
          <td><%= u.get("email") %></td>
          <td><%= u.get("phone") %></td>
          <td><%= u.get("account_no") %></td>
          <td>₹ <%= u.get("balance") %></td>

          <td>
            <span class="badge-status <%= "ACTIVE".equals(u.get("status")) ? "active" : "blocked" %>">
              <%= u.get("status") %>
            </span>
          </td>

          <td>

    <form action="${pageContext.request.contextPath}/admin/action"
          method="post"
          style="display:inline;">

      <input type="hidden" name="userId"
             value="<%= u.get("user_id") %>">

      <% if ("ACTIVE".equals(u.get("status"))) { %>

        <input type="hidden" name="action" value="block">

        <button class="btn-action block">
            Block
        </button>

      <% } else { %>

        <input type="hidden" name="action" value="activate">

        <button class="btn-action activate">
            Activate
        </button>

      <% } %>
    </form>

    <form action="${pageContext.request.contextPath}/admin/delete-user"
          method="post"
          style="display:inline;"
          onsubmit="return confirm('Delete this user?');">

        <input type="hidden"
               name="userId"
               value="<%= u.get("user_id") %>">

        <button type="submit"
                class="btn-action block">
            Delete
        </button>

    </form>

</td>
        </tr>
      <%
        }
      %>
      </tbody>
    </table>
  </div>
</div>

<script>
function filterTable() {
  var q = document.getElementById('searchBox').value.toLowerCase();
  var rows = document.querySelectorAll('#userTable tbody tr');

  for (var i = 0; i < rows.length; i++) {
    rows[i].style.display =
      rows[i].textContent.toLowerCase().indexOf(q) > -1 ? '' : 'none';
  }
}
</script>

</body>
</html>