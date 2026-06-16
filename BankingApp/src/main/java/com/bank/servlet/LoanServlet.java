package com.bank.servlet;

import com.bank.dao.AccountDAO;
import com.bank.dao.LoanDAO;
import com.bank.model.Account;
import com.bank.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@WebServlet("/loan")
public class LoanServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect("login.html"); return;
        }
        User user = (User) session.getAttribute("user");
        List<Map<String,String>> loans   = new LoanDAO().getUserLoans(user.getUserId());
        Account                  account = new AccountDAO().getAccountByUserId(user.getUserId());
        req.setAttribute("loans",   loans);
        req.setAttribute("account", account);
        req.getRequestDispatcher("loan.jsp").forward(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect("login.html"); return;
        }
        User user = (User) session.getAttribute("user");
        try {
            String     accNo   = req.getParameter("accountNo");
            String     type    = req.getParameter("loanType");
            BigDecimal amount  = new BigDecimal(req.getParameter("amount"));
            String     purpose = req.getParameter("purpose");
            boolean    ok      = new LoanDAO().applyLoan(user.getUserId(), accNo, type, amount, purpose);
            res.sendRedirect("loan?msg=" + (ok ? "applied" : "failed"));
        } catch (Exception e) {
            res.sendRedirect("loan?error=invalid");
        }
    }
}
