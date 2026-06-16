package com.bank.dao;

import com.bank.util.DBConnection;
import java.sql.*;
import java.util.*;
import java.math.BigDecimal;

public class AdminDAO {

    private Connection conn = DBConnection.getConnection();

    public Map<String,String> getDashboardStats() {
        Map<String,String> s = new HashMap<>();
        try {
            ResultSet rs;

            rs = conn.prepareStatement("SELECT COUNT(*) FROM users WHERE role='USER'").executeQuery();
            if (rs.next()) s.put("totalUsers", rs.getString(1));

            rs = conn.prepareStatement("SELECT COUNT(*) FROM accounts").executeQuery();
            if (rs.next()) s.put("totalAccounts", rs.getString(1));

            rs = conn.prepareStatement(
                "SELECT COUNT(*) FROM transactions WHERE DATE(txn_date)=CURDATE()"
            ).executeQuery();
            if (rs.next()) s.put("txnToday", rs.getString(1));

            rs = conn.prepareStatement(
                "SELECT COALESCE(SUM(amount),0) FROM transactions WHERE txn_type='CREDIT' AND DATE(txn_date)=CURDATE()"
            ).executeQuery();
            if (rs.next()) s.put("depositsToday", rs.getString(1));

            rs = conn.prepareStatement(
                "SELECT COALESCE(SUM(balance),0) FROM accounts"
            ).executeQuery();
            if (rs.next()) s.put("totalBalance", rs.getString(1));

            rs = conn.prepareStatement(
                "SELECT COUNT(*) FROM loans WHERE status='PENDING'"
            ).executeQuery();
            if (rs.next()) s.put("pendingLoans", rs.getString(1));

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return s;
    }

    public List<Map<String,String>> getAllUsers() {
        List<Map<String,String>> list = new ArrayList<>();

        String sql =
            "SELECT u.*,a.account_no,a.balance,a.status AS acc_status " +
            "FROM users u LEFT JOIN accounts a ON u.user_id=a.user_id " +
            "WHERE u.role='USER' ORDER BY u.created_at DESC";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Map<String,String> m = new HashMap<>();

                m.put("user_id", String.valueOf(rs.getInt("user_id")));
                m.put("full_name", rs.getString("full_name"));
                m.put("email", rs.getString("email"));
                m.put("phone", rs.getString("phone") != null ? rs.getString("phone") : "");
                m.put("status", rs.getString("status"));
                m.put("account_no", rs.getString("account_no") != null ? rs.getString("account_no") : "");

                BigDecimal bv = rs.getBigDecimal("balance");
                m.put("balance", bv != null ? bv.toString() : "0.00");

                list.add(m);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean setUserStatus(int userId, String status) {
        try {
            PreparedStatement ps = conn.prepareStatement(
                "UPDATE users SET status=? WHERE user_id=?"
            );
            ps.setString(1, status);
            ps.setInt(2, userId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Map<String,String>> getAllTransactions() {
        List<Map<String,String>> list = new ArrayList<>();

        String sql =
            "SELECT t.*,u.full_name FROM transactions t " +
            "JOIN accounts a ON t.account_no=a.account_no " +
            "JOIN users u ON a.user_id=u.user_id " +
            "ORDER BY t.txn_date DESC LIMIT 100";

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Map<String,String> m = new HashMap<>();

                m.put("txn_id", String.valueOf(rs.getInt("txn_id")));
                m.put("full_name", rs.getString("full_name"));
                m.put("account_no", rs.getString("account_no"));
                m.put("txn_type", rs.getString("txn_type"));

                BigDecimal amt = rs.getBigDecimal("amount");
                m.put("amount", amt != null ? amt.toString() : "0.00");

                m.put("description", rs.getString("description") != null ? rs.getString("description") : "");
                m.put("txn_date", String.valueOf(rs.getTimestamp("txn_date")));

                list.add(m);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;

    }

    public boolean deleteUser(int userId) {

        try {

            PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM users WHERE user_id=?"
            );

            ps.setInt(1, userId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    }