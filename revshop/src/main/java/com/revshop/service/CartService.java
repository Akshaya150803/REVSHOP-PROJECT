package com.revshop.service;

import java.util.List;

import com.revshop.dao.CartDAO;
import com.revshop.model.CartItem;

public class CartService {

    private CartDAO dao = new CartDAO();

    public void addToCart(int userId, int productId, int quantity) {
        dao.addToCart(userId, productId, quantity);
    }

    public void removeFromCart(int userId, int productId) {
        dao.removeFromCart(userId, productId);
    }

    public List<CartItem> viewCart(int userId) {
        return dao.viewCart(userId);
    }

    public void clearCart(int userId) {
        dao.clearCart(userId);
    }
}
