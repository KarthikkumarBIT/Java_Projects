package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.User;
import util.DBConnection;


public class UserDAOImpl implements UserDAO {

    @Override
    public void createUser(User user) throws Exception {
        String sql = "INSERT INTO users (account_number, name, balance, phone, is_frozen) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, user.getAccountNumber());
            ps.setString(2, user.getName());
            ps.setDouble(3, user.getBalance());
            ps.setString(4, user.getPhone());
            ps.setBoolean(5, user.isFrozen());
            ps.executeUpdate();
        }
    }

    @Override
    public User getUser(long accountNumber) throws Exception {
        String sql = "SELECT * FROM users WHERE account_number = ?";
        try (Connection con = DBConnection.getConnection();
               PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, accountNumber);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(
                        rs.getLong("account_number"),
                        rs.getString("name"),
                        rs.getDouble("balance"),
                        rs.getString("phone"),
                        rs.getBoolean("is_frozen")
                    );
                }
            }
        }
        return null;
    }


    @Override
    public void updateUser(User user) throws Exception {
        String sql = "UPDATE users SET name = ?, balance = ?, phone = ?, is_frozen = ? WHERE account_number = ?";
        try (Connection con = DBConnection.getConnection();
               PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, user.getName());
            ps.setDouble(2, user.getBalance());
            ps.setString(3, user.getPhone());
            ps.setBoolean(4, user.isFrozen());
            ps.setLong(5, user.getAccountNumber());
            ps.executeUpdate();
        }
    }

    @Override
    public void deleteUser(long accountNumber) throws Exception {
        String sql = "DELETE FROM users WHERE account_number = ?";
        try (Connection con = DBConnection.getConnection();
              PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, accountNumber);
            ps.executeUpdate();
        }
    }


    @Override
    public List<User> getAllUsers() throws Exception {

        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM users";

        try (Connection con = DBConnection.getConnection();
              Statement st = con.createStatement();
              ResultSet rs = st.executeQuery(sql)) {
                
            while (rs.next()) {
                list.add(new User(
                    rs.getLong("account_number"),
                    rs.getString("name"),
                    rs.getDouble("balance"),
                    rs.getString("phone"),
                    rs.getBoolean("is_frozen")
                ));
            }
        }
        return list;
    }
}