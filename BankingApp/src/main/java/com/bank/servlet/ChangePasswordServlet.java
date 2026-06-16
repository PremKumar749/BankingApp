package com.bank.servlet;

import com.bank.dao.UserDAO;
import com.bank.model.User;
import com.bank.util.DBConnection;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@WebServlet("/changepass")
public class ChangePasswordServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect("login.html"); return;
        }
        User   user    = (User) session.getAttribute("user");
        String oldPass = req.getParameter("oldPass");
        String newPass = req.getParameter("newPass");
        String confirm = req.getParameter("confirmPass");

        if (!newPass.equals(confirm)) { res.sendRedirect("profile?error=mismatch"); return; }
        if (newPass.length() < 6)     { res.sendRedirect("profile?error=short");    return; }

        UserDAO dao   = new UserDAO();
        User    check = dao.loginUser(user.getEmail(), oldPass);
        if (check == null) { res.sendRedirect("profile?error=wrongpass"); return; }

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                    "UPDATE users SET password=? WHERE user_id=?");
            ps.setString(1, dao.hashPassword(newPass));
            ps.setInt(2, user.getUserId());
            ps.executeUpdate();
            session.invalidate();
            res.sendRedirect("login.html?msg=passchanged");
        } catch (SQLException e) {
            res.sendRedirect("profile?error=failed");
        }
    }
}
