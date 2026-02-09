package com.revshop.service;

import java.util.List;

import com.revshop.dao.ProductDAO;
import com.revshop.model.Product;

public class ProductService {

    private ProductDAO productDAO = new ProductDAO();

    // ---------- BUYER METHODS ----------
    public List<Product> getAllProducts() {
        return productDAO.getAllProducts();
    }

    public Product getProductById(int productId) {
        return productDAO.getProductById(productId);
    }

    public List<Product> searchProducts(String keyword) {
        return productDAO.searchProducts(keyword);
    }

    // ---------- SELLER METHODS ----------
    public int addProduct(Product product) {
        return productDAO.addProduct(product);
    }

    public List<Product> getProductsBySeller(int sellerId) {
        return productDAO.getProductsBySeller(sellerId);
    }

    public boolean updateProduct(
            int productId,
            int sellerId,
            double price,
            double mrp,
            String description) {

        return productDAO.updateProduct(
                productId, sellerId, price, mrp, description);
    }

    public boolean deleteProduct(int productId, int sellerId) {
        return productDAO.deleteProduct(productId, sellerId);
    }
}
