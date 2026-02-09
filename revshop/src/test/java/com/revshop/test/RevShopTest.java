package com.revshop.test;

import static org.junit.Assert.*;

import java.util.List;

import org.junit.Before;
import org.junit.Test;

import com.revshop.model.*;
import com.revshop.service.*;

public class RevShopTest {

    UserService userService = new UserService();
    ProductService productService = new ProductService();
    CartService cartService = new CartService();
    OrderService orderService = new OrderService();
    ReviewService reviewService = new ReviewService();
    FavoriteService favoriteService = new FavoriteService();

    int userId;
    int productId;

    // 🔹 RUNS BEFORE EVERY TEST
    @Before
    public void setup() {

        // 1️⃣ Get an existing BUYER from DB
        User user = userService.login("jahnavi@gmail.com", "jahnavi");
        assertNotNull("Test user not found in DB", user);
        userId = user.getUserId();

        // 2️⃣ Get an existing product
        List<Product> products = productService.getAllProducts();
        assertFalse("No products in DB", products.isEmpty());
        productId = products.get(0).getProductId();
    }

    // ================= LOGIN =================

    @Test
    public void testLoginSuccess() {
        User user = userService.login("jahnavi@gmail.com", "jahnavi");
        assertNotNull(user);
    }

    // ================= CART =================

    @Test
    public void testAddToCart() {
        cartService.addToCart(userId, productId, 1);
        List<CartItem> cart = cartService.viewCart(userId);
        assertFalse(cart.isEmpty());
    }

    // ================= ORDER =================

    @Test
    public void testPlaceOrder() {

        cartService.addToCart(userId, productId, 1);
        List<CartItem> cart = cartService.viewCart(userId);

        double total = 0;
        for (CartItem ci : cart) {
            total += ci.getPrice() * ci.getQuantity();
        }

        Order order = new Order();
        order.setUserId(userId);
        order.setTotalAmount(total);

        int orderId = orderService.placeOrder(order, cart);
        assertTrue(orderId > 0);
    }

    // ================= REVIEW =================

    @Test
    public void testAddReview() {

        Review r = new Review();
        r.setProductId(productId);
        r.setUserId(userId);
        r.setRating(5);
        r.setReviewComment("JUnit review test");

        boolean added = reviewService.addReview(r);
        assertTrue(added);
    }

    // ================= FAVORITES =================

    @Test
    public void testAddFavorite() {

        favoriteService.addFavorite(userId, productId);
        List<Product> favs = favoriteService.viewFavorites(userId);
        assertNotNull(favs);
    }
}
