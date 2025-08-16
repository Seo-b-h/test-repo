package com.example.demo.test;

import java.time.LocalDate;
import java.util.List;

public interface AnalyticsService {
    ChartDtos.Series revenueByDay(LocalDate from, LocalDate to);
    ChartDtos.Series ordersByDay(LocalDate from, LocalDate to);
    List<TopProduct> topProducts(LocalDate from, LocalDate to, int limit);

    record TopProduct(Long productId, String productName, long quantity, long amount) {}
}