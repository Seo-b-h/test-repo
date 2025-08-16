package com.example.demo.test;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    private final AnalyticsService service;
    public AnalyticsController(AnalyticsService service) { this.service = service; }

    @GetMapping("/charts/revenue")
    public ApiResponse<ChartDtos.Series> revenue(
            @RequestParam LocalDate from, @RequestParam LocalDate to) {
        return ApiResponse.ok(service.revenueByDay(from, to));
    }

    @GetMapping("/charts/orders")
    public ApiResponse<ChartDtos.Series> orders(
            @RequestParam LocalDate from, @RequestParam LocalDate to) {
        return ApiResponse.ok(service.ordersByDay(from, to));
    }

    @GetMapping("/top-products")
    public ApiResponse<List<AnalyticsService.TopProduct>> topProducts(
            @RequestParam LocalDate from, @RequestParam LocalDate to,
            @RequestParam(defaultValue = "10") int limit) {
        return ApiResponse.ok(service.topProducts(from, to, limit));
    }
}