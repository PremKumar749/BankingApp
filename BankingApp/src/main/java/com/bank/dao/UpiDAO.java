package com.bank.dao;

import com.bank.util.DBConnection;
import java.math.BigDecimal;
import java.sql.*;

public class UpiDAO {

    private Connection conn = DBConnection.getConnection();

    public String getUpiId(int userId) {
        try {
            PreparedStatement ps = conn.prepareStatement(
                "SELECT upi_id FROM upi_ids WHERE user_id=? AND is_active=1");
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getString("upi_id");
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public String getAccountByUpi(String upiId) {
        try {
            PreparedStatement ps = conn.prepareStatement(
                "SELECT account_no FROM upi_ids WHERE upi_id=? AND is_active=1");
            ps.setString(1, upiId.trim().toLowerCase());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getString("account_no");
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public String upiPay(String fromAcc, String toUpiId, BigDecimal amount) {
        String toAcc = getAccountByUpi(toUpiId);
        if (toAcc == null)         return "UPI ID not found";
        if (toAcc.equals(fromAcc)) return "Cannot pay to yourself";
        return new AccountDAO().transfer(fromAcc, toAcc, amount);
    }

    public boolean upiExists(String upiId) {
        return getAccountByUpi(upiId) != null;
    }
}