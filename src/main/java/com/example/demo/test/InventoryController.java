package com.example.demo.test;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService service;

    @GetMapping("/{productId}")
    public ApiResponse<Integer> getStock(@PathVariable Long productId) {
        return ApiResponse.ok(service.getStockByProductId(productId));
    }

    @PostMapping("/batch")
    public ApiResponse<List<StockView>> getStocks(@RequestBody List<Long> productIds) {
        return ApiResponse.ok(service.getStocksByProductIds(productIds));
    }

    @GetMapping
    public ApiResponse<List<StockView>> search(
            @RequestParam(required = false) String q,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ApiResponse.ok(service.searchActiveStocks(q, page, size));
    }
}