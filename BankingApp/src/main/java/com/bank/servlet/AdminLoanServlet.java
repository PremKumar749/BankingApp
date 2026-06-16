package com.bank.servlet;

import com.bank.dao.LoanDAO;
import com.bank.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@WebServlet("/admin/loans")
public class AdminLoanServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect(req.getContextPath() + "/login.html");
            return;
        }

        User user = (User) session.getAttribute("user");

        if (!"ADMIN".equalsIgnoreCase(user.getRole())) {
            res.sendRedirect(req.getContextPath() + "/dashboard");
            return;
        }

        LoanDAO dao = new LoanDAO();

        List<Map<String,String>> loans = dao.getAllLoans();

        req.setAttribute("loans", loans);

        req.getRequestDispatcher("/admin/loan-requests.jsp")
           .forward(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        int loanId = Integer.parseInt(req.getParameter("loanId"));
        String status = req.getParameter("status");

        LoanDAO dao = new LoanDAO();

        dao.updateLoanStatus(loanId, status);

        res.sendRedirect(req.getContextPath() + "/admin/loans");
    }
}