package com.example.demo.test;

public class ProductDtos {
    public record Create(String name, Long price, String description, Integer stock, Boolean active) {}
    public record Update(String name, Long price, String description, Integer stock, Boolean active) {}
    public record Response(Long id, String name, Long price, String description, Integer stock, Boolean active) {}
}