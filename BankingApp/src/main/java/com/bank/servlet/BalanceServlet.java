package com.bank.servlet;

import com.bank.dao.AccountDAO;
import com.bank.dao.UpiDAO;
import com.bank.model.Account;
import com.bank.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/balance")
public class BalanceServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect("login.html"); return;
        }
        User user = (User) session.getAttribute("user");
        Account account = new AccountDAO().getAccountByUserId(user.getUserId());
        String  upiId   = new UpiDAO().getUpiId(user.getUserId());
        req.setAttribute("account", account);
        req.setAttribute("upiId",   upiId);
        req.getRequestDispatcher("balance.jsp").forward(req, res);
    }
}
