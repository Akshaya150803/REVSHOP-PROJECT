package com.revshop.service;

import java.util.List;

import com.revshop.dao.OrderDAO;
import com.revshop.model.CartItem;
import com.revshop.model.Order;

public class OrderService {

    private OrderDAO orderDAO = new OrderDAO();

    // ================= PLACE ORDER =================
    public int placeOrder(Order order, List<CartItem> cartItems) {
        return orderDAO.placeOrder(order, cartItems);
    }

    // ================= BUYER ORDER HISTORY =================
    public void viewOrdersByUser(int userId) {
        orderDAO.viewOrdersByUser(userId);
    }

    // ================= SELLER VIEW ORDERS =================
    public void viewOrdersBySeller(int sellerId) {
        orderDAO.viewOrdersBySeller(sellerId);
    }
}
