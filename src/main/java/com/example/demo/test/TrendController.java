package com.example.demo.test;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/trends")
public class TrendController {
    private final TrendService service;
    public TrendController(TrendService service) { this.service = service; }

    @GetMapping("/revenue")
    public ApiResponse<TrendDtos.RevenueTrend> revenue(
            @RequestParam LocalDate from,
            @RequestParam LocalDate to,
            @RequestParam(defaultValue = "7") int window) {
        return ApiResponse.ok(service.revenueTrend(from, to, window));
    }

    @GetMapping("/products")
    public ApiResponse<List<TrendDtos.ProductGrowth>> productGrowth(
            @RequestParam LocalDate from,
            @RequestParam LocalDate to,
            @RequestParam(defaultValue = "10") int limit) {
        return ApiResponse.ok(service.productGrowth(from, to, limit));
    }
}