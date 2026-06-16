package com.bank.servlet;

import com.bank.dao.UserDAO;
import com.bank.model.User;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        String fullName = req.getParameter("fullName");
        String email    = req.getParameter("email");
        String password = req.getParameter("password");
        String phone    = req.getParameter("phone");
        String address  = req.getParameter("address");

        if (fullName == null || email == null || password == null
                || fullName.trim().isEmpty() || email.trim().isEmpty() || password.isEmpty()) {
            res.sendRedirect("register.html?error=empty"); return;
        }

        UserDAO dao = new UserDAO();
        if (dao.emailExists(email.trim())) {
            res.sendRedirect("register.html?error=exists"); return;
        }

        User user = new User();
        user.setFullName(fullName.trim());
        user.setEmail(email.trim());
        user.setPassword(password);
        user.setPhone(phone != null ? phone.trim() : "");
        user.setAddress(address != null ? address.trim() : "");

        boolean ok = dao.registerUser(user);
        res.sendRedirect(ok ? "login.html?msg=registered" : "register.html?error=failed");
    }
}


