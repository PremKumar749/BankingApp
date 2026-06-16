package com.bank.servlet;

import com.bank.dao.AccountDAO;
import com.bank.dao.TransactionDAO;
import com.bank.dao.UpiDAO;
import com.bank.model.Account;
import com.bank.model.Transaction;
import com.bank.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
        	res.sendRedirect(req.getContextPath() + "/login.html"); return;
        }
        User user = (User) session.getAttribute("user");

        AccountDAO     accDao = new AccountDAO();
        TransactionDAO txnDao = new TransactionDAO();
        UpiDAO         upiDao = new UpiDAO();

        Account            account = accDao.getAccountByUserId(user.getUserId());
        String             upiId   = upiDao.getUpiId(user.getUserId());
        List<Transaction>  txnList = txnDao.getTransactions(
                account != null ? account.getAccountNo() : "");

        req.setAttribute("account", account);
        req.setAttribute("upiId",   upiId);
        req.setAttribute("txnList", txnList);
        req.getRequestDispatcher("dashboard.jsp").forward(req, res);
    }
}

