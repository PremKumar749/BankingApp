package com.bank.servlet;

import com.bank.dao.UpiDAO;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/verify-upi")
public class VerifyUPIServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        res.setContentType("application/json");
        res.setCharacterEncoding("UTF-8");
        String upiId = req.getParameter("upiId");
        if (upiId == null || upiId.trim().isEmpty()) {
            res.getWriter().write("{\"exists\":false}"); return;
        }
        boolean exists = new UpiDAO().upiExists(upiId.trim());
        res.getWriter().write("{\"exists\":" + exists + "}");
    }
}
