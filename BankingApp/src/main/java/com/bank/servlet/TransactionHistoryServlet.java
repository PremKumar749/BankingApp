package com.bank.servlet;

import com.bank.dao.AccountDAO;
import com.bank.dao.TransactionDAO;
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

@WebServlet("/transactions")
public class TransactionHistoryServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect("login.html"); return;
        }
        User user = (User) session.getAttribute("user");

        AccountDAO     accDao = new AccountDAO();
        TransactionDAO txnDao = new TransactionDAO();

        Account           account = accDao.getAccountByUserId(user.getUserId());
        List<Transaction> txnList = txnDao.getTransactions(
                account != null ? account.getAccountNo() : "");

        req.setAttribute("account", account);
        req.setAttribute("txnList", txnList);
        req.getRequestDispatcher("transactions.jsp").forward(req, res);
    }
}
