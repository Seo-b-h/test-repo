package com.example.demo.test;

import java.time.LocalDate;
import java.util.List;

public interface TrendService {
    TrendDtos.RevenueTrend revenueTrend(LocalDate from, LocalDate to, int window);
    List<TrendDtos.ProductGrowth> productGrowth(LocalDate from, LocalDate to, int limit);
}