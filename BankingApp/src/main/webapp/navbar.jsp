<%@ page import="com.bank.model.User" %>
<%
    User navUser = (User) session.getAttribute("user");
    String ctx = request.getContextPath(); // ✅ important
%>


<nav class="navbar">

  <!-- Logo -->
  <div class="logo">&#127970; SecureBank</div>

  <!-- Navigation Links -->
  <div class="nav-links">
    <a href="<%= ctx %>/dashboard"    class="btn-nav">&#127968; Home</a>
    <a href="<%= ctx %>/balance"      class="btn-nav">&#128179; Balance</a>
    <a href="<%= ctx %>/deposit.html" class="btn-nav">&#128176; Deposit</a>
    <a href="<%= ctx %>/withdraw.html"class="btn-nav">&#127991; Withdraw</a>
    <a href="<%= ctx %>/transfer.html"class="btn-nav">&#128260; Transfer</a>
    <a href="<%= ctx %>/upi.html"     class="btn-nav">&#128242; UPI</a>
    <a href="<%= ctx %>/transactions" class="btn-nav">&#128202; History</a>
    <a href="<%= ctx %>/statement"    class="btn-nav">&#128220; Statement</a>
    <a href="<%= ctx %>/beneficiary"  class="btn-nav">&#128101; Payees</a>
    <a href="<%= ctx %>/loan"         class="btn-nav">&#127970; Loans</a>
    <a href="<%= ctx %>/profile"      class="btn-nav">&#128100; Profile</a>
    <a href="<%= ctx %>/logout"       class="btn-nav">&#9203; Logout</a>
  </div>

  <!-- User -->
  <div class="nav-user">
    <% if (navUser != null) { %>

        <% if ("ADMIN".equals(navUser.getRole())) { %>
            &#128081; <%= navUser.getFullName() %>
        <% } else { %>
            &#128100; <%= navUser.getFullName() %>
        <% } %>

    <% } else { %>
        &#128100; Guest
    <% } %>
  </div>

</nav>