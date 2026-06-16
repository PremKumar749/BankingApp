package com.bank.servlet;

import com.bank.dao.AccountDAO;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLEncoder;

@WebServlet("/transaction")
public class TransactionServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect(req.getContextPath() + "/login.html");
            return;
        }

        String type      = req.getParameter("type");
        String amountStr = req.getParameter("amount");
        String accountNo = req.getParameter("accountNo");
        String desc      = req.getParameter("description");

        if (desc == null || desc.trim().isEmpty()) {
            desc = (type != null ? type.toUpperCase() : "TXN");
        }

        BigDecimal amount;

        try {
            amount = new BigDecimal(amountStr);
            if (amount.compareTo(BigDecimal.ZERO) <= 0)
                throw new NumberFormatException();
        } catch (Exception e) {
            String page = (type != null ? type : "transaction");
            res.sendRedirect(req.getContextPath() + "/" + page + ".html?error=invalidAmount");
            return;
        }

        AccountDAO dao = new AccountDAO();
        String result = "failed";

        if ("deposit".equals(type)) {
            result = dao.deposit(accountNo, amount, desc) ? "success" : "failed";

        } else if ("withdraw".equals(type)) {
            result = dao.withdraw(accountNo, amount, desc);

        } else if ("transfer".equals(type)) {
            String toAcc = req.getParameter("toAccount");
            result = dao.transfer(accountNo, toAcc, amount);
        }

        if ("success".equals(result)) {

            // 🔔 Notification insert
            try {
                java.sql.Connection conn =
                        com.bank.util.DBConnection.getConnection();

                java.sql.PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO notifications(user_id,message) VALUES(?,?)"
                );

                int userId = (Integer) session.getAttribute("userId");

                String msg = "";

                if ("deposit".equals(type)) {
                    msg = "Amount Rs." + amount + " deposited successfully";
                }
                else if ("withdraw".equals(type)) {
                    msg = "Amount Rs." + amount + " withdrawn successfully";
                }
                else if ("transfer".equals(type)) {
                    msg = "Amount Rs." + amount + " transferred successfully";
                }

                ps.setInt(1, userId);
                ps.setString(2, msg);

                ps.executeUpdate();

            } catch (Exception e) {
                e.printStackTrace();
            }

            res.sendRedirect(req.getContextPath() + "/dashboard?msg=" + type + "ok");

        } else {

            res.sendRedirect(req.getContextPath() + "/" + type + ".html?error="
                    + URLEncoder.encode(result, "UTF-8"));
        }
    }
}