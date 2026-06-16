package com.bank.dao;

import com.bank.util.DBConnection;
import java.math.BigDecimal;
import java.sql.*;
import java.util.*;

public class LoanDAO {

    private Connection conn = DBConnection.getConnection();

    public boolean applyLoan(int userId, String accountNo, String type,
                             BigDecimal amount, String purpose) {
        try {
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO loans (user_id,account_no,loan_type,amount,purpose) VALUES (?,?,?,?,?)");
            ps.setInt(1, userId); ps.setString(2, accountNo);
            ps.setString(3, type); ps.setBigDecimal(4, amount); ps.setString(5, purpose);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    public List<Map<String,String>> getUserLoans(int userId) {
        List<Map<String,String>> list = new ArrayList<Map<String,String>>();
        try {
            PreparedStatement ps = conn.prepareStatement(
                "SELECT * FROM loans WHERE user_id=? ORDER BY applied_at DESC");
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Map<String,String> m = new HashMap<String,String>();
                m.put("loan_id",   String.valueOf(rs.getInt("loan_id")));
                m.put("loan_type", rs.getString("loan_type"));
                m.put("amount",    rs.getBigDecimal("amount").toString());
                m.put("purpose",   rs.getString("purpose"));
                m.put("status",    rs.getString("status"));
                list.add(m);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public List<Map<String,String>> getAllLoans() {
        List<Map<String,String>> list = new ArrayList<Map<String,String>>();
        try {
            PreparedStatement ps = conn.prepareStatement(
                "SELECT l.*,u.full_name,u.email FROM loans l " +
                "JOIN users u ON l.user_id=u.user_id ORDER BY l.applied_at DESC");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Map<String,String> m = new HashMap<String,String>();
                m.put("loan_id",   String.valueOf(rs.getInt("loan_id")));
                m.put("full_name", rs.getString("full_name"));
                m.put("email",     rs.getString("email"));
                m.put("loan_type", rs.getString("loan_type"));
                m.put("amount",    rs.getBigDecimal("amount").toString());
                m.put("status",    rs.getString("status"));
                list.add(m);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public boolean updateLoanStatus(int loanId, String status) {
        try {
            PreparedStatement ps = conn.prepareStatement(
                "UPDATE loans SET status=? WHERE loan_id=?");
            ps.setString(1, status); ps.setInt(2, loanId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }
}