package com.revshop.service;

import java.util.List;
import com.revshop.dao.FavoriteDAO;
import com.revshop.model.Product;

public class FavoriteService {

    private FavoriteDAO dao = new FavoriteDAO();

    public void addFavorite(int userId, int productId) {
        dao.addFavorite(userId, productId);
    }

    public List<Product> viewFavorites(int userId) {
        return dao.viewFavorites(userId);
    }
}
