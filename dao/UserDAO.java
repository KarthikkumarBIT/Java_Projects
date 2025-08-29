package dao;

import java.util.List;
import model.User;


public interface UserDAO {
    
    void createUser(User user) throws Exception;
    
    User getUser(long accountNumber) throws Exception;
    
    void updateUser(User user) throws Exception;
    
    void deleteUser(long accountNumber) throws Exception;
    
    List<User> getAllUsers() throws Exception;
    
}