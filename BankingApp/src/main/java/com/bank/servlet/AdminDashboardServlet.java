package com.bank.servlet;

import com.bank.dao.AdminDAO;
import com.bank.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.Map;

@WebServlet("/admin/dashboard")
public class AdminDashboardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect(req.getContextPath() + "/login.html");
            return;
        }

        User user = (User) session.getAttribute("user");

        if (user.getRole() == null ||
            !"ADMIN".equalsIgnoreCase(user.getRole())) {
            res.sendRedirect(req.getContextPath() + "/dashboard");
            return;
        }

        AdminDAO dao = new AdminDAO();
        Map<String, String> stats = dao.getDashboardStats();

        if (stats == null) {
            stats = java.util.Collections.emptyMap();
        }

        req.setAttribute("stats", stats);

        req.getRequestDispatcher("/admin/admin-dashboard.jsp")
           .forward(req, res);
    }
}
