package model;

public class User {
    private long accountNumber;
    private String name;
    private double balance;
    private String phone;
    private boolean isFrozen;


    public User(long accountNumber, String name, double balance, String phone, boolean isFrozen) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
        this.phone = phone;
        this.isFrozen = isFrozen;
    }


    public long getAccountNumber() { return accountNumber; }

    public void setAccountNumber(long accountNumber) { this.accountNumber = accountNumber; }
    
    public String getName() { return name; }
    
    public void setName(String name) { this.name = name; }
    
    public double getBalance() { return balance; }
    
    public void setBalance(double balance) { this.balance = balance; }
    
    public String getPhone() { return phone; }
    
    public void setPhone(String phone) { this.phone = phone; }
    
    public boolean isFrozen() { return isFrozen; }

    public void setFrozen(boolean frozen) { isFrozen = frozen; }

    @Override
    public String toString() {
        return "User{" +
        "accountNumber=" + accountNumber +
        ", name='" + name + '\'' +
        ", balance=" + balance +
        ", phone='" + phone + '\'' +
        ", isFrozen=" + isFrozen +
        '}';
    }
}