package com.example.demo.test;

public class CartDtos {
    public record Add(Long productId, Integer quantity) {}
    public record UpdateQuantity(Integer quantity) {}
    public record Item(Long id, Long productId, String productName, Long price, Integer quantity) {}
}