package service;

import dao.UserDAO;
import dao.UserDAOImpl;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import model.User;
import util.DBConnection;


public class UserServiceImpl implements UserService {
    private final UserDAO userDAO = new UserDAOImpl();

    @Override
    public void deposit(long accountNumber, double amount) throws Exception {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        
        synchronized (getLock(accountNumber)) {
            User user = userDAO.getUser(accountNumber);
            if (user == null) throw new RuntimeException("Account not found");
            if (user.isFrozen()) throw new RuntimeException("Account is frozen");
            user.setBalance(user.getBalance() + amount);
            userDAO.updateUser(user);
        }

    }


    @Override
    public void withdraw(long accountNumber, double amount) throws Exception {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        
        synchronized (getLock(accountNumber)) {
            User user = userDAO.getUser(accountNumber);
            if (user == null) throw new RuntimeException("Account not found");
            if (user.isFrozen()) throw new RuntimeException("Account is frozen");
            if (user.getBalance() < amount) throw new RuntimeException("Insufficient funds");
            user.setBalance(user.getBalance() - amount);
            userDAO.updateUser(user);
        }

    }

    @Override
    public double getBalance(long accountNumber) throws Exception {
        User user = userDAO.getUser(accountNumber);
        if (user == null) throw new RuntimeException("Account not found");
        return user.getBalance();
    }


    @Override
    public void transfer(long fromAcc, long toAcc, double amount) throws Exception {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
                
            try (Connection con = DBConnection.getConnection()) {
                    try {
                    con.setAutoCommit(false);

                    double fromBalance = getBalanceForUpdate(con, fromAcc);
                    double toBalance = getBalanceForUpdate(con, toAcc);

                    if (fromBalance < amount) throw new RuntimeException("Insufficient funds in source account");

                    updateBalance(con, fromAcc, fromBalance - amount);
                    updateBalance(con, toAcc, toBalance + amount);

                    con.commit();
                    } catch (Exception ex) {
                        con.rollback();
                        throw ex;
                    } finally {
                        con.setAutoCommit(true);
                    }
            }
    }


    private double getBalanceForUpdate(Connection con, long acc) throws Exception {
        String sql = "SELECT balance, is_frozen FROM users WHERE account_number = ? FOR UPDATE";
        
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, acc);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    boolean frozen = rs.getBoolean("is_frozen");
                    if (frozen) throw new RuntimeException("Account " + acc + " is frozen");
                    return rs.getDouble("balance");
                } else {
                    throw new RuntimeException("Account not found: " + acc);
                }
            }
        }
    }

    private void updateBalance(Connection con, long acc, double newBalance) throws Exception {
        String sql = "UPDATE users SET balance = ? WHERE account_number = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, newBalance);
            ps.setLong(2, acc);
            ps.executeUpdate();
        }
    }


    @Override
    public void freezeAccount(long accountNumber) throws Exception {
        User user = userDAO.getUser(accountNumber);
        
        if (user == null) throw new RuntimeException("Account not found");
        user.setFrozen(true);
        userDAO.updateUser(user);
    }

    @Override
    public void UnfreezeAccount(long accountNumber) throws Exception {
        User user = userDAO.getUser(accountNumber);
        
        if (user == null) throw new RuntimeException("Account not found");
        
        user.setFrozen(false);
        userDAO.updateUser(user);
    }

    @Override
    public void createUser(User user) throws Exception {
        userDAO.createUser(user);
    }


    @Override
    public void deleteUser(long accountNumber) throws Exception {
        userDAO.deleteUser(accountNumber);
    }


    @Override
    public List<User> getAllUsers() throws Exception {
        return userDAO.getAllUsers();
    }


    private static Object getLock(long accountNumber) {
        return ("ACC_LOCK_" + accountNumber).intern();
    }
}