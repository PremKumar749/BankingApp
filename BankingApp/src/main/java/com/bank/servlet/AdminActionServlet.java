package com.bank.servlet;

import com.bank.dao.AdminDAO;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/admin/action")
public class AdminActionServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect(req.getContextPath() + "/login.html");
            return;
        }

        String action = req.getParameter("action");

        int userId;
        try {
            userId = Integer.parseInt(req.getParameter("userId"));
        } catch (Exception e) {
            res.sendRedirect(req.getContextPath() + "/admin/users?error=invalid_user");
            return;
        }

        AdminDAO dao = new AdminDAO();

        if ("block".equalsIgnoreCase(action)) {
            dao.setUserStatus(userId, "BLOCKED");
        } else if ("activate".equalsIgnoreCase(action)) {
            dao.setUserStatus(userId, "ACTIVE");
        }

        res.sendRedirect(req.getContextPath() + "/admin/users");
    }
}