package controller;


import java.util.List;
import model.User;
import service.UserService;
import service.UserServiceImpl;


public class AdminController {
    private final UserService userService = new UserServiceImpl();

    public void createUser(User user) throws Exception {
        userService.createUser(user);
        System.out.println("Account created: " + user.getAccountNumber());
    }

    public void modifyUser(User user) throws Exception {
        userService.createUser(user);
        System.out.println("User modified.");
    }


    public void freezeUser(long acc) throws Exception {
        userService.freezeAccount(acc);
        System.out.println("Account frozen: " + acc);
    }
    
    public void UnfreezeUser(long acc) throws Exception{
        userService.UnfreezeAccount(acc);
        System.out.println("Account Unfrozen: " + acc);
    }

    public void deleteUser(long acc) throws Exception {
        userService.deleteUser(acc);
        System.out.println("Account deleted: " + acc);
    }


    public List<model.User> listAll() throws Exception {
        return userService.getAllUsers();
    }

}   