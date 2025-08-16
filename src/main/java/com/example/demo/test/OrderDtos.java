package com.example.demo.test;

import java.util.List;

public class OrderDtos {
    public record Create(List<Item> items) {
        public record Item(Long productId, Integer quantity) {}
    }
    public record Response(Long id, String status, Long totalPrice, List<Line> lines) {
        public record Line(Long productId, String productName, Integer quantity, Long unitPrice) {}
    }
}