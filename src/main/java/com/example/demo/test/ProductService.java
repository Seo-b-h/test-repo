package com.example.demo.test;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductService {
    ProductDtos.Response create(ProductDtos.Create req);
    ProductDtos.Response get(Long id);
    Page<ProductDtos.Response> list(String q, Pageable pageable);
    ProductDtos.Response update(Long id, ProductDtos.Update req);
    void delete(Long id);
}