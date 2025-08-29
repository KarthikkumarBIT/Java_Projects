package controller;


import service.UserService;
import service.UserServiceImpl;

public class UserController {
    private final UserService userService = new UserServiceImpl();

    public void deposit(long acc, double amt) throws Exception {
        userService.deposit(acc, amt);
        System.out.println("Deposit successful");
    }

    public void withdraw(long acc, double amt) throws Exception {
        userService.withdraw(acc, amt);
        System.out.println("Withdraw successful");
    }

    public void transfer(long from, long to, double amt) throws Exception {
        userService.transfer(from, to, amt);
        System.out.println("Transfer successful");
    }

    public void balance(long acc) throws Exception {
        double b = userService.getBalance(acc);
        System.out.println("Balance: " + b);
    }
}