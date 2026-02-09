package com.revshop.service;

import com.revshop.dao.InventoryDAO;
import com.revshop.model.Inventory;

public class InventoryService {

    private InventoryDAO dao = new InventoryDAO();

    public void addInventory(Inventory inv) {
        dao.addInventory(inv);
    }

    public void showLowStockAlerts(int sellerId) {
        dao.showLowStockAlerts(sellerId);
    }
}
