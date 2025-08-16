package com.example.demo.test;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class InventoryServiceImpl implements InventoryService {
    private final ProductRepository productRepository;

    @Override
    public int getStockByProductId(Long productId) {
        Product p = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("상품이 존재하지 않습니다."));
        return p.getStock();
    }

    @Override
    public List<StockView> getStocksByProductIds(List<Long> productIds) {
        return productRepository.findAllById(productIds).stream()
                .map(p -> new StockView(p.getId(), p.getName(), p.getStock(), p.getActive()))
                .toList();
    }

    @Override
    public List<StockView> searchActiveStocks(String q, int page, int size) {
        return (q == null || q.isBlank()
                ? productRepository.findByActiveTrue(PageRequest.of(page, size))
                : productRepository.findByNameContainingIgnoreCaseAndActiveTrue(q, PageRequest.of(page, size)))
                .map(p -> new StockView(p.getId(), p.getName(), p.getStock(), p.getActive()))
                .toList();
    }
}