package com.bank.servlet;

import com.bank.dao.UserDAO;
import com.bank.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        HttpSession session = req.getSession(false);

        if (session != null && session.getAttribute("user") != null) {
            User u = (User) session.getAttribute("user");

            // ✅ FIX: redirect to servlet, not JSP
            res.sendRedirect(req.getContextPath() + (
                    "ADMIN".equals(u.getRole())
                    ? "/admin/dashboard"
                    : "/dashboard"
            ));
            return;
        }

        res.sendRedirect(req.getContextPath() + "/login.html");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String email    = req.getParameter("email") != null ? req.getParameter("email").trim() : "";
        String password = req.getParameter("password") != null ? req.getParameter("password") : "";

        if (email.isEmpty() || password.isEmpty()) {
            res.sendRedirect(req.getContextPath() + "/login.html?error=empty");
            return;
        }

        UserDAO dao = new UserDAO();
        User user = dao.loginUser(email, password);

        if (user != null) {
            HttpSession old = req.getSession(false);
            if (old != null) old.invalidate();

            HttpSession session = req.getSession(true);
            session.setAttribute("user", user);
            session.setAttribute("userId", user.getUserId());
            session.setMaxInactiveInterval(30 * 60);

            // ✅ FIX: redirect to servlet, not JSP
            res.sendRedirect(req.getContextPath() + (
                    "ADMIN".equals(user.getRole())
                    ? "/admin/dashboard"
                    : "/dashboard"
            ));
        } else {
            res.sendRedirect(req.getContextPath() + "/login.html?error=invalid");
        }
    }
}