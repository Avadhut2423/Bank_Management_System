package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.model.Transaction;
import com.model.User;
import com.util.DBConnection;

public class UserDAO {

    // Existing register() method
    public boolean register(User user) {
        boolean success = false;
        try {
            Connection conn = DBConnection.getConnection();
            System.out.println("✅ DB Connected");

            String sql = "INSERT INTO users(name, password, balance) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, user.getName());
            ps.setString(2, user.getPassword());
            ps.setDouble(3, user.getBalance());

            int rows = ps.executeUpdate();
            System.out.println("Rows inserted: " + rows);
            if (rows > 0) {
                success = true;
            }

            ps.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();  // Print exact error in Eclipse Console
        }
        return success;
    }

    // ✅ Add this login() method for authentication
    public static User login(String name, String password) {
        User user = null;
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "SELECT * FROM users WHERE name = ? AND password = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                user = new User();
                user.setId(rs.getInt("id"));
                user.setName(rs.getString("name"));
                user.setPassword(rs.getString("password"));
                user.setBalance(rs.getDouble("balance"));
            }

            rs.close();
            ps.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return user;
    }
    public static boolean deposit(int userId, double amount) {
        boolean success = false;
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "UPDATE users SET balance = balance + ? WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setDouble(1, amount);
            ps.setInt(2, userId);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                success = true;
            }

            ps.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return success;
    }
    public static boolean withdraw(int userId, double amount) {
        boolean success = false;
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "UPDATE users SET balance = balance - ? WHERE id = ? AND balance >= ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setDouble(1, amount);
            ps.setInt(2, userId);
            ps.setDouble(3, amount); // Check sufficient balance in SQL itself

            int rows = ps.executeUpdate();
            if (rows > 0) {
                success = true;
            }

            ps.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return success;
    }
    public static List<Transaction> getTransactions(int userId) {
        List<Transaction> list = new ArrayList<>();
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "SELECT * FROM transactions WHERE user_id = ? ORDER BY date DESC";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Transaction t = new Transaction();
                t.setId(rs.getInt("id"));
                t.setUserId(rs.getInt("user_id"));
                t.setType(rs.getString("type"));
                t.setAmount(rs.getDouble("amount"));
                t.setDate(rs.getTimestamp("date"));
                list.add(t);
            }

            rs.close();
            ps.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

}
