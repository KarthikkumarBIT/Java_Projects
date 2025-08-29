package service;


import java.util.List;
import model.User;


public interface UserService {
    void deposit(long accountNumber, double amount) throws Exception;
    
    void withdraw(long accountNumber, double amount) throws Exception;
    
    double getBalance(long accountNumber) throws Exception;
    
    void transfer(long fromAcc, long toAcc, double amount) throws Exception;
    
    void freezeAccount(long accountNumber) throws Exception;

    void UnfreezeAccount(long accountNumber) throws Exception;
    
    void createUser(User user) throws Exception;
    
    void deleteUser(long accountNumber) throws Exception;
    
    List<User> getAllUsers() throws Exception;
}