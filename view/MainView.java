package view;


import controller.AdminController;
import controller.UserController;
import java.util.List;
import java.util.Scanner;
import model.User;


public class MainView {
    private static final Scanner sc = new Scanner(System.in);
    private static final AdminController admin = new AdminController();
    private static final UserController userCtrl = new UserController();
    
    
    public static void main(String[] args) {
        
        System.out.println("=== Banking App (JDBC) ===");
        while (true) {
            System.out.println("1. Admin\n2. User\n3. Exit");
            int role = Integer.parseInt(sc.nextLine());
            try {
                if (role == 1) adminMenu();
                else if (role == 2) userMenu();
                else break;
            }
            catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Bye!");
    }
     
        private static void adminMenu() throws Exception {
            while (true) {
                System.out.println("--- Admin ---\n1. Create account\n2. Delete account\n3. Freeze account\n4. UnFreeze account\n5. List all\n6. Back");
                int ch = Integer.parseInt(sc.nextLine());
                if (ch == 1) {
                    System.out.print("Account number: "); long acc = Long.parseLong(sc.nextLine());
                    System.out.print("Name: "); String name = sc.nextLine();
                    System.out.print("Initial balance: "); double bal = Double.parseDouble(sc.nextLine());
                    System.out.print("Phone: "); String phone = sc.nextLine();
                    User u = new User(acc, name, bal, phone, false);
                    admin.createUser(u);
                } else if (ch == 2) {
                    System.out.print("Account number to delete: "); long acc = Long.parseLong(sc.nextLine());
                    admin.deleteUser(acc);
                } else if (ch == 3) {
                    System.out.print("Account number to freeze: "); long acc = Long.parseLong(sc.nextLine());
                    admin.freezeUser(acc);
                } else if(ch==4){
                    System.out.print("Account number to Unfreeze: "); long acc = Long.parseLong(sc.nextLine());
                admin.UnfreezeUser(acc);
            } 
            
            else if (ch == 5) {
                List<User> all = admin.listAll();
                all.forEach(System.out::println);
            } 
            else break;
        }
    }

    private static void userMenu() throws Exception {
        
        while (true) {
            System.out.println("--- User ---\n1. Deposit\n2. Withdraw\n3. Transfer\n4. Balance\n5. Back");
            int ch = Integer.parseInt(sc.nextLine());
            
            if (ch == 1) {
                System.out.print("Acc: "); long acc = Long.parseLong(sc.nextLine());
                System.out.print("Amount: "); double amt = Double.parseDouble(sc.nextLine());
                new Thread(()->{
                    try {
                        userCtrl.deposit(acc, amt);
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }).start();
            } else if (ch == 2) {
                System.out.print("Acc: "); long acc = Long.parseLong(sc.nextLine());
                System.out.print("Amount: "); double amt = Double.parseDouble(sc.nextLine());
                new Thread(()->{
                    try {
                        userCtrl.withdraw(acc, amt);
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }).start();
            } else if (ch == 3) {
                System.out.print("From: "); long from = Long.parseLong(sc.nextLine());
                System.out.print("To: "); long to = Long.parseLong(sc.nextLine());
                System.out.print("Amount: "); double amt = Double.parseDouble(sc.nextLine());
                new Thread(()->{
                    try {
                        userCtrl.transfer(from, to, amt);
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }).start();
            } else if (ch == 4) {
                System.out.print("Acc: "); long acc = Long.parseLong(sc.nextLine());
                new Thread(()->{
                    try {
                        userCtrl.balance(acc);
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }).start();
            } else break;
        }
    }
}