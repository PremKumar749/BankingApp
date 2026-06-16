package com.bank.dao;

import com.bank.model.User;
import com.bank.util.DBConnection;

import java.security.MessageDigest;
import java.sql.*;

public class UserDAO {

    public String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes("UTF-8"));

            StringBuilder sb = new StringBuilder();
            for (byte b : hash) sb.append(String.format("%02x", b));

            return sb.toString();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean registerUser(User user) {

        String sql = "INSERT INTO users (full_name,email,password,phone,address,role,status) " +
                     "VALUES (?,?,?,?,?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            String hashed = hashPassword(user.getPassword());
            if (hashed == null) return false;

            ps.setString(1, user.getFullName());
            ps.setString(2, user.getEmail());
            ps.setString(3, hashed);
            ps.setString(4, user.getPhone());
            ps.setString(5, user.getAddress());
            ps.setString(6, "USER");
            ps.setString(7, "ACTIVE");

            int rows = ps.executeUpdate();

            if (rows > 0) {

                ResultSet rs = ps.getGeneratedKeys();

                if (rs.next()) {
                    int newUserId = rs.getInt(1);

                    String accNo = createAccountForUser(newUserId);

                    if (accNo != null) {
                        createUpiId(newUserId, accNo,
                                user.getFullName().toLowerCase().replaceAll("\\s+", "")
                                        + newUserId + "@securebank");
                    }
                }

                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    private String createAccountForUser(int userId) throws SQLException {

    	String accNo = "ACC" + (10000 + userId);

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
            		 "INSERT INTO accounts (account_no,user_id,account_type,balance,status) VALUES (? , ? , 'SAVINGS' , 0.00 , 'ACTIVE')")) {

            ps.setString(1, accNo);
            ps.setInt(2, userId);
            ps.executeUpdate();
        }

        return accNo;
    }

    private void createUpiId(int userId, String accNo, String upiId) throws SQLException {

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "INSERT INTO upi_ids (upi_id,account_no,user_id) VALUES (?,?,?)")) {

            ps.setString(1, upiId);
            ps.setString(2, accNo);
            ps.setInt(3, userId);

            ps.executeUpdate();
        }
    }

    public User loginUser(String email, String password) {

        String sql = "SELECT * FROM users WHERE email=? AND password=? AND status='ACTIVE'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);

            String hashed = hashPassword(password);
            if (hashed == null) return null;

            ps.setString(2, hashed);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                User u = new User();
                u.setUserId(rs.getInt("user_id"));
                u.setFullName(rs.getString("full_name"));
                u.setEmail(rs.getString("email"));
                u.setRole(rs.getString("role"));
                u.setStatus(rs.getString("status"));
                u.setPhone(rs.getString("phone"));
                u.setAddress(rs.getString("address"));
                return u;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public boolean emailExists(String email) {

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "SELECT user_id FROM users WHERE email=?")) {

            ps.setString(1, email);
            return ps.executeQuery().next();

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public User getUserById(int userId) {

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "SELECT * FROM users WHERE user_id=?")) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                User u = new User();
                u.setUserId(rs.getInt("user_id"));
                u.setFullName(rs.getString("full_name"));
                u.setEmail(rs.getString("email"));
                u.setPhone(rs.getString("phone"));
                u.setAddress(rs.getString("address"));
                u.setRole(rs.getString("role"));
                u.setStatus(rs.getString("status"));
                return u;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}
