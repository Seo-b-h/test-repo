package com.example.demo.test;

import java.time.LocalDate;
import java.util.List;

public class SalesReportDtos {
    public record Request(LocalDate from, LocalDate to) {}
    public record Summary(LocalDate from, LocalDate to, long orderCount, long revenueTotal, List<TopItem> topItems) {}
    public record TopItem(Long productId, String productName, long quantity, long amount) {}
}