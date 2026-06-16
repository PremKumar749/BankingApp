package com.bank.servlet;

import com.bank.dao.AccountDAO;
import com.bank.dao.UpiDAO;
import com.bank.model.Account;
import com.bank.model.User;
import com.bank.util.DBConnection;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect("login.html"); return;
        }
        User    user    = (User) session.getAttribute("user");
        Account account = new AccountDAO().getAccountByUserId(user.getUserId());
        String  upiId   = new UpiDAO().getUpiId(user.getUserId());
        req.setAttribute("account", account);
        req.setAttribute("upiId",   upiId);
        req.getRequestDispatcher("profile.jsp").forward(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect("login.html"); return;
        }
        User   user    = (User) session.getAttribute("user");
        String phone   = req.getParameter("phone");
        String address = req.getParameter("address");
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                    "UPDATE users SET phone=?, address=? WHERE user_id=?");
            ps.setString(1, phone);
            ps.setString(2, address);
            ps.setInt(3, user.getUserId());
            ps.executeUpdate();
            user.setPhone(phone);
            user.setAddress(address);
            session.setAttribute("user", user);
            res.sendRedirect("profile?msg=updated");
        } catch (SQLException e) {
            res.sendRedirect("profile?error=failed");
        }
    }
}
