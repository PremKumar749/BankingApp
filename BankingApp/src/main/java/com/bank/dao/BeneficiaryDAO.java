package com.bank.dao;

import com.bank.util.DBConnection;
import java.sql.*;
import java.util.*;

public class BeneficiaryDAO {

    private Connection conn = DBConnection.getConnection();

    public List<Map<String,String>> getBeneficiaries(int userId) {
        List<Map<String,String>> list = new ArrayList<Map<String,String>>();
        try {
            PreparedStatement ps = conn.prepareStatement(
                "SELECT * FROM beneficiaries WHERE user_id=? ORDER BY added_at DESC");
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Map<String,String> m = new HashMap<String,String>();
                m.put("ben_id",     String.valueOf(rs.getInt("ben_id")));
                m.put("name",       rs.getString("name"));
                m.put("account_no", rs.getString("account_no"));
                m.put("bank_name",  rs.getString("bank_name"));
                list.add(m);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public boolean addBeneficiary(int userId, String name, String accountNo, String bankName) {
        try {
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO beneficiaries (user_id,name,account_no,bank_name) VALUES (?,?,?,?)");
            ps.setInt(1, userId); ps.setString(2, name);
            ps.setString(3, accountNo); ps.setString(4, bankName);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }

    public boolean deleteBeneficiary(int benId, int userId) {
        try {
            PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM beneficiaries WHERE ben_id=? AND user_id=?");
            ps.setInt(1, benId); ps.setInt(2, userId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }
}