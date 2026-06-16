package com.bank.dao;

import com.bank.model.Transaction;
import com.bank.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    public List<Transaction> getTransactions(String accountNo) {

        List<Transaction> list = new ArrayList<>();

        if (accountNo == null || accountNo.isEmpty()) return list;

        String sql = "SELECT * FROM transactions WHERE account_no=? ORDER BY txn_date DESC LIMIT 50";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, accountNo);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Transaction t = new Transaction();
                t.setTxnId(rs.getInt("txn_id"));
                t.setAccountNo(rs.getString("account_no"));
                t.setTxnType(rs.getString("txn_type"));

                // ✔ FIX: avoid BigDecimal crash
                t.setAmount(rs.getBigDecimal("amount") != null
                        ? rs.getBigDecimal("amount")
                        : java.math.BigDecimal.ZERO);

                t.setBalanceAfter(rs.getBigDecimal("balance_after") != null
                        ? rs.getBigDecimal("balance_after")
                        : java.math.BigDecimal.ZERO);

                t.setDescription(rs.getString("description"));
                t.setTxnDate(rs.getTimestamp("txn_date"));

                list.add(t);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}