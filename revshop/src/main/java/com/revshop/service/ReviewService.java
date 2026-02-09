package com.revshop.service;

import java.util.List;

import com.revshop.dao.ReviewDAO;
import com.revshop.model.Review;

public class ReviewService {

    private ReviewDAO reviewDAO = new ReviewDAO();

    // ---------- ADD REVIEW ----------
    public boolean addReview(Review review) {
        return reviewDAO.addReview(review);
    }

    // ---------- BUYER VIEW REVIEWS BY PRODUCT ----------
    public List<Review> getReviewsByProduct(int productId) {
        return reviewDAO.getReviewsByProduct(productId);
    }

    // ---------- SELLER VIEW REVIEWS ----------
    public void viewReviewsBySeller(int sellerId) {
        reviewDAO.viewReviewsBySeller(sellerId);
    }
}
