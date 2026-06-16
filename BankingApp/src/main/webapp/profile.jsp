<%@ page language="java" contentType="text/html;charset=UTF-8" %>
<%@ page import="com.bank.model.*" %>
<% User user=(User)session.getAttribute("user");
   if(user==null){response.sendRedirect("login.html");return;}
   Account account=(Account)request.getAttribute("account");
   String upiId=(String)request.getAttribute("upiId");
   String msg=request.getParameter("msg");
   String err=request.getParameter("error"); %>
<!DOCTYPE html><html><head><meta charset="UTF-8">
<title>Profile - SecureBank</title>
<link rel="stylesheet" href="css/style.css"></head>
<body>
<%@ include file="navbar.jsp" %>
<div class="dashboard-wrap">
  <h2 style="margin-bottom:18px">👤 My Profile</h2>
  <% if("updated".equals(msg)){%><div class="msg-success">✅ Profile updated!</div><%}%>
  <% if("passchanged".equals(msg)){%><div class="msg-success">✅ Password changed!</div><%}%>
  <% if(err!=null){%><div class="msg-error">❌ <%=err.equals("mismatch")?"Passwords don't match":err.equals("wrongpass")?"Old password incorrect":"Error: "+err%></div><%}%>

  <div class="g2-profile">
    <!-- Left: Profile Info -->
    <div class="card">
      <h3>Personal Information</h3>
      <form action="profile" method="post">
        <div class="info-row"><label>Full Name</label><input type="text" value="<%=user.getFullName()%>" disabled class="input-disabled"></div>
        <div class="info-row"><label>Email</label><input type="email" value="<%=user.getEmail()%>" disabled class="input-disabled"></div>
        <div class="info-row"><label>Phone</label><input type="tel" name="phone" value="<%=user.getPhone()!=null?user.getPhone():""%>"></div>
        <div class="info-row"><label>Address</label><textarea name="address" rows="2"><%=user.getAddress()!=null?user.getAddress():""%></textarea></div>
        <button type="submit" class="btn-submit">Update Profile</button>
      </form>
    </div>

    <!-- Right: Account + Password -->
    <div>
      <div class="card" style="margin-bottom:14px">
        <h3>Account Information</h3>
        <div class="info-row"><label>Account No</label><span class="info-val"><%=account!=null?account.getAccountNo():"N/A"%></span></div>
        <div class="info-row"><label>Account Type</label><span class="info-val"><%=account!=null?account.getAccountType():""%></span></div>
        <div class="info-row"><label>Balance</label><span class="info-val">₹ <%=account!=null?account.getBalance():"0"%></span></div>
        <div class="info-row"><label>UPI ID</label><span class="info-val upi-highlight"><%=upiId!=null?upiId:"N/A"%></span></div>
        <div class="info-row"><label>Status</label><span class="badge-status active"><%=user.getStatus()%></span></div>
        <div class="info-row"><label>Role</label><span class="info-val"><%=user.getRole()%></span></div>
      </div>

      <div class="card">
        <h3>Change Password</h3>
        <form action="changepass" method="post">
          <div class="info-row"><label>Old Password</label><input type="password" name="oldPass" required></div>
          <div class="info-row"><label>New Password</label><input type="password" name="newPass" required></div>
          <div class="info-row"><label>Confirm New</label><input type="password" name="confirmPass" required></div>
          <button type="submit" class="btn-submit">Change Password</button>
        </form>
      </div>
    </div>
  </div>
</div></body></html>