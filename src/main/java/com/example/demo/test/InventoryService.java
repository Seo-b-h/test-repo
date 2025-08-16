package com.example.demo.test;

import java.util.List;

public interface InventoryService {
    int getStockByProductId(Long productId);
    List<StockView> getStocksByProductIds(List<Long> productIds);
    List<StockView> searchActiveStocks(String q, int page, int size);
}