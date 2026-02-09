package com.revshop.main;

import java.util.List;
import java.util.Scanner;

import com.revshop.model.Inventory;
import com.revshop.model.Product;
import com.revshop.model.User;
import com.revshop.service.InventoryService;
import com.revshop.service.NotificationService;
import com.revshop.service.OrderService;
import com.revshop.service.ProductService;
import com.revshop.service.ReviewService;
import com.revshop.service.UserService;

public class SellerMenu {

    public static void show(User user) {

        Scanner sc = new Scanner(System.in);

        ProductService productService = new ProductService();
        InventoryService inventoryService = new InventoryService();
        OrderService orderService = new OrderService();
        ReviewService reviewService = new ReviewService();
        NotificationService notificationService = new NotificationService();
        UserService userService = new UserService();

        int choice;

        do {
            System.out.println("\n=== SELLER MENU ===");
            System.out.println("1. Add Product");
            System.out.println("2. Update Product");
            System.out.println("3. Delete Product");
            System.out.println("4. View My Products");
            System.out.println("5. View Orders");
            System.out.println("6. View Reviews");
            System.out.println("7. Inventory Alerts");
            System.out.println("8. View Notifications");
            System.out.println("9. Change Password");
            System.out.println("0. Logout");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

            // ---------- ADD PRODUCT ----------
            case 1:
                Product p = new Product();
                p.setSellerId(user.getUserId());

                System.out.println("Categories: 1 Electronics | 2 Clothing | 3 Books");
                System.out.print("Category ID: ");
                p.setCategoryId(sc.nextInt());
                sc.nextLine();

                System.out.print("Product Name: ");
                p.setProductName(sc.nextLine());

                System.out.print("Description: ");
                p.setDescription(sc.nextLine());

                System.out.print("Price: ");
                p.setPrice(sc.nextDouble());

                System.out.print("MRP: ");
                p.setMrp(sc.nextDouble());

                int pid = productService.addProduct(p);

                if (pid > 0) {
                    Inventory inv = new Inventory();
                    inv.setProductId(pid);

                    System.out.print("Stock Quantity: ");
                    inv.setStockQty(sc.nextInt());

                    System.out.print("Threshold: ");
                    inv.setThreshold(sc.nextInt());

                    inventoryService.addInventory(inv);
                    System.out.println("Product & Inventory added successfully");
                }
                break;

            // ---------- UPDATE PRODUCT ----------
            case 2:
                System.out.print("Product ID: ");
                int upId = sc.nextInt();

                System.out.print("New Price: ");
                double price = sc.nextDouble();

                System.out.print("New MRP: ");
                double mrp = sc.nextDouble();
                sc.nextLine();

                System.out.print("New Description: ");
                String desc = sc.nextLine();

                productService.updateProduct(upId, user.getUserId(), price, mrp, desc);
                System.out.println("Product updated");
                break;

            // ---------- DELETE PRODUCT ----------
            case 3:
                System.out.print("Product ID to delete: ");
                int delId = sc.nextInt();

                productService.deleteProduct(delId, user.getUserId());
                System.out.println("Product deleted");
                break;

            // ---------- VIEW MY PRODUCTS ----------
            case 4:
                List<Product> products =
                    productService.getProductsBySeller(user.getUserId());

                for (Product prod : products) {
                    System.out.println(
                        prod.getProductId() + " | " +
                        prod.getProductName() + " | ₹" +
                        prod.getPrice()
                    );
                }
                break;

            // ---------- VIEW ORDERS ----------
            case 5:
                orderService.viewOrdersBySeller(user.getUserId());
                break;

            // ---------- VIEW REVIEWS ----------
            case 6:
                reviewService.viewReviewsBySeller(user.getUserId());
                break;

            // ---------- INVENTORY ALERTS ----------
            case 7:
                inventoryService.showLowStockAlerts(user.getUserId());
                break;

             // ---------- VIEW NOTIFICATIONS ----------
            case 8:
                List<com.revshop.model.Notification> notes =
                    notificationService.getNotifications(user.getUserId());

                if (notes.isEmpty()) {
                    System.out.println("No notifications available");
                } else {
                    notes.forEach(n ->
                        System.out.println(n.getMessage() + " | " + n.getCreatedAt())
                    );
                }
                break;


            // ---------- CHANGE PASSWORD ----------
            case 9:
                System.out.print("Old Password: ");
                String oldPwd = sc.nextLine();

                System.out.print("New Password: ");
                String newPwd = sc.nextLine();

                boolean changed =
                    userService.changePassword(user, oldPwd, newPwd);

                System.out.println(
                    changed ? "Password changed successfully"
                            : "Old password incorrect"
                );
                break;

            case 0:
                System.out.println("Logged out");
                break;

            default:
                System.out.println("Invalid choice");
            }

        } while (choice != 0);
    }
}
