package com.bank.dao;

import com.bank.model.Notification;
import com.bank.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NotificationDAO {

    private Connection conn = DBConnection.getConnection();

    public void addNotification(int userId, String message) {

        try {
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO notifications(user_id,message) VALUES(?,?)"
            );

            ps.setInt(1, userId);
            ps.setString(2, message);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Notification> getNotifications(int userId) {

        List<Notification> list = new ArrayList<>();

        try {
            PreparedStatement ps = conn.prepareStatement(
                "SELECT * FROM notifications WHERE user_id=? ORDER BY id DESC"
            );

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Notification n = new Notification();

                n.setId(rs.getInt("id"));
                n.setUserId(rs.getInt("user_id"));
                n.setMessage(rs.getString("message"));
                n.setRead(rs.getBoolean("is_read"));
                n.setCreatedAt(String.valueOf(rs.getTimestamp("created_at")));

                list.add(n);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}