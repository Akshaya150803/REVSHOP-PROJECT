package com.revshop.main;

import java.util.List;
import java.util.Scanner;

import com.revshop.model.CartItem;
import com.revshop.model.Order;
import com.revshop.model.Product;
import com.revshop.model.Review;
import com.revshop.model.User;
import com.revshop.service.CartService;
import com.revshop.service.FavoriteService;
import com.revshop.service.NotificationService;

import com.revshop.service.OrderService;
import com.revshop.service.ProductService;
import com.revshop.service.ReviewService;
import com.revshop.service.UserService;

public class BuyerMenu {

    public static void show(User user) {

        Scanner sc = new Scanner(System.in);

        ProductService productService = new ProductService();
        CartService cartService = new CartService();
        OrderService orderService = new OrderService();
        ReviewService reviewService = new ReviewService();
        FavoriteService favoriteService = new FavoriteService();
        UserService userService = new UserService();

        int choice;

        do {
            System.out.println("\n=== BUYER MENU ===");
            System.out.println("1. View Products");
            System.out.println("2. View Product Details");
            System.out.println("3. Search Products");
            System.out.println("4. Add to Cart");
            System.out.println("5. Remove from Cart");
            System.out.println("6. View Cart");
            System.out.println("7. Checkout");
            System.out.println("8. View Orders");
            System.out.println("9. Add Review");
            System.out.println("10. Add to Favorites");
            System.out.println("11. View Favorites");
            System.out.println("12. Change Password");
        	System.out.println("13. View Notifications");

            System.out.println("0. Logout");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

            // ---------------- VIEW PRODUCTS ----------------
            case 1:
                List<Product> products = productService.getAllProducts();
                for (Product p : products) {
                    System.out.println(
                        p.getProductId() + " | " +
                        p.getProductName() + " | ₹" +
                        p.getPrice()
                    );
                }
                break;

            // ---------------- VIEW PRODUCT DETAILS ----------------
            case 2:
                System.out.print("Enter Product ID: ");
                int detailPid = sc.nextInt();
                sc.nextLine();

                Product prod = productService.getProductById(detailPid);
                if (prod == null) {
                    System.out.println("Product not found");
                    break;
                }

                System.out.println("Name: " + prod.getProductName());
                System.out.println("Price: ₹" + prod.getPrice());
                System.out.println("Description: " + prod.getDescription());

                List<Review> reviews =
                    reviewService.getReviewsByProduct(detailPid);

                if (reviews.isEmpty()) {
                    System.out.println("No reviews yet");
                } else {
                    System.out.println("Reviews:");
                    for (Review r : reviews) {
                        System.out.println(
                            "⭐ " + r.getRating() + " - " + r.getReviewComment()
                        );
                    }
                }
                break;

            // ---------------- SEARCH PRODUCTS ----------------
            case 3:
                System.out.print("Enter keyword: ");
                String keyword = sc.nextLine();

                List<Product> results =
                    productService.searchProducts(keyword);

                if (results.isEmpty()) {
                    System.out.println("No products found");
                } else {
                    for (Product p : results) {
                        System.out.println(
                            p.getProductId() + " | " +
                            p.getProductName() + " | ₹" +
                            p.getPrice()
                        );
                    }
                }
                break;

            // ---------------- ADD TO CART ----------------
            case 4:
                System.out.print("Product ID: ");
                int addPid = sc.nextInt();

                System.out.print("Quantity: ");
                int qty = sc.nextInt();

                cartService.addToCart(user.getUserId(), addPid, qty);
                System.out.println("Added to cart");
                break;

            // ---------------- REMOVE FROM CART ----------------
            case 5:
                System.out.print("Product ID to remove: ");
                int remPid = sc.nextInt();

                cartService.removeFromCart(user.getUserId(), remPid);
                System.out.println("Removed from cart");
                break;

            // ---------------- VIEW CART ----------------
            case 6:
                List<CartItem> cartItems =
                    cartService.viewCart(user.getUserId());

                if (cartItems.isEmpty()) {
                    System.out.println("Cart is empty");
                } else {
                    for (CartItem ci : cartItems) {
                        System.out.println(
                            ci.getProductName() +
                            " | Qty: " + ci.getQuantity()
                        );
                    }
                }
                break;

            // ---------------- CHECKOUT ----------------
             // ---------------- CHECKOUT ----------------
             // ---------------- CHECKOUT ----------------
            case 7:
                List<CartItem> checkoutItems =
                    cartService.viewCart(user.getUserId());

                if (checkoutItems.isEmpty()) {
                    System.out.println("Cart is empty");
                    break;
                }

                sc.nextLine(); // consume newline

                // ===== SHIPPING ADDRESS =====
                System.out.println("Enter Shipping Address:");
                String shippingAddress = sc.nextLine();

                // ===== BILLING ADDRESS =====
                System.out.println("Enter Billing Address:");
                String billingAddress = sc.nextLine();

                // ===== PAYMENT SIMULATION =====
                System.out.println("Select Payment Method:");
                System.out.println("1. Credit Card");
                System.out.println("2. Debit Card");
                System.out.println("3. UPI");
                System.out.print("Enter choice: ");
                int payChoice = sc.nextInt();

                System.out.println("Processing payment...");
                System.out.println("Payment successful (SIMULATED)");

                double total = 0;
                for (CartItem ci : checkoutItems) {
                    total += ci.getQuantity() * ci.getPrice();
                }

                Order order = new Order();
                order.setUserId(user.getUserId());
                order.setTotalAmount(total);

                int orderId = orderService.placeOrder(order, checkoutItems);

                if (orderId > 0) {
                    System.out.println("Order placed successfully!");
                    System.out.println("Order ID: " + orderId);
                    cartService.clearCart(user.getUserId());
                } else {
                    System.out.println("Checkout failed");
                }
                break;


            // ---------------- VIEW ORDERS ----------------
            case 8:
                orderService.viewOrdersByUser(user.getUserId());
                break;

            // ---------------- ADD REVIEW ----------------
            case 9:
                Review r = new Review();

                System.out.print("Product ID: ");
                r.setProductId(sc.nextInt());

                System.out.print("Rating (1–5): ");
                r.setRating(sc.nextInt());
                sc.nextLine();

                System.out.print("Comment: ");
                r.setReviewComment(sc.nextLine());

                r.setUserId(user.getUserId());

                boolean reviewAdded =
                    reviewService.addReview(r);

                System.out.println(
                    reviewAdded ? "Review added successfully"
                                : "Failed to add review"
                );
                break;

            // ---------------- ADD TO FAVORITES ----------------
            case 10:
                System.out.print("Product ID: ");
                int favPid = sc.nextInt();

                favoriteService.addFavorite(user.getUserId(), favPid);
                System.out.println("Added to favorites");
                break;

            // ---------------- VIEW FAVORITES ----------------
            case 11:
                List<Product> favs =
                    favoriteService.viewFavorites(user.getUserId());

                if (favs.isEmpty()) {
                    System.out.println("No favorites yet");
                } else {
                    for (Product fp : favs) {
                        System.out.println(
                            fp.getProductName() + " | ₹" + fp.getPrice()
                        );
                    }
                }
                break;

            // ---------------- CHANGE PASSWORD ----------------
            case 12:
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
             // ---------------- VIEW NOTIFICATIONS ----------------
            case 13:
            	NotificationService notificationService = new NotificationService();


                notificationService.getNotifications(user.getUserId())
                    .forEach(n ->
                        System.out.println(n.getMessage() + " | " + n.getCreatedAt())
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
