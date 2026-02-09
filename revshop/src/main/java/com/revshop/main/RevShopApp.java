package com.revshop.main;

import java.util.Scanner;


import com.revshop.model.User;
import com.revshop.service.UserService;

public class RevShopApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UserService userService = new UserService();
        int choice;

        do {
            System.out.println("\n=== Welcome to RevShop ===");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Forgot Password");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                // ================= REGISTER =================
                case 1:
                    User u = new User();

                    System.out.print("Full Name: ");
                    u.setFullName(sc.nextLine());

                    System.out.print("Email: ");
                    u.setEmail(sc.nextLine());

                    System.out.print("Password: ");
                    u.setPassword(sc.nextLine());

                    System.out.print("Role (BUYER / SELLER): ");
                    u.setRole(sc.nextLine());

                    System.out.print("Security Hint: ");
                    u.setSecurityHint(sc.nextLine());

                    System.out.print("Security Answer: ");
                    u.setSecurityAnswer(sc.nextLine());

                    boolean registered = userService.register(u);
                    System.out.println(
                        registered ? "Registration successful"
                                   : "Registration failed"
                    );
                    break;

                // ================= LOGIN =================
                case 2:
                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Password: ");
                    String pwd = sc.nextLine();

                    User user = userService.login(email, pwd);

                    if (user != null) {
                        System.out.println("Login Successful!");
                        System.out.println(
                            "Welcome " + user.getFullName() +
                            " (" + user.getRole() + ")"
                        );

                        if ("SELLER".equals(user.getRole())) {
                            SellerMenu.show(user);
                        } else {
                            BuyerMenu.show(user);
                        }

                    } else {
                        System.out.println("Invalid email or password");
                    }
                    break;

                // ================= FORGOT PASSWORD =================
                case 3:
                    System.out.print("Enter registered email: ");
                    String mail = sc.nextLine();

                    String hint = userService.getSecurityHint(mail);

                    if (hint == null) {
                        System.out.println("Email not found");
                        break;
                    }

                    System.out.println("Security Hint: " + hint);
                    System.out.print("Answer: ");
                    String ans = sc.nextLine();

                    System.out.print("New Password: ");
                    String newPwd = sc.nextLine();

                    boolean reset =
                        userService.resetPassword(mail, ans, newPwd);

                    System.out.println(
                        reset ? "Password reset successful"
                              : "Incorrect answer"
                    );
                    break;

                case 0:
                    System.out.println("Thank you for using RevShop");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 0);

        sc.close();
    }
    
}
