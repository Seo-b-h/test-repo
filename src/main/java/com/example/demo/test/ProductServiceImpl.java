package com.example.demo.test;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductServiceImpl implements ProductService {
    private final ProductRepository repo;

    @Override
    public ProductDtos.Response create(ProductDtos.Create req) {
        Product p = repo.save(Product.builder()
                .name(req.name())
                .price(req.price())
                .description(req.description())
                .stock(req.stock())
                .active(req.active() == null ? Boolean.TRUE : req.active())
                .build());
        return toRes(p);
    }

    @Override @Transactional(readOnly = true)
    public ProductDtos.Response get(Long id) {
        return repo.findById(id).map(this::toRes)
                .orElseThrow(() -> new IllegalArgumentException("상품이 존재하지 않습니다."));
    }

    @Override @Transactional(readOnly = true)
    public Page<ProductDtos.Response> list(String q, Pageable pageable) {
        return (q == null || q.isBlank()
                ? repo.findByActiveTrue(pageable)
                : repo.findByNameContainingIgnoreCaseAndActiveTrue(q, pageable))
                .map(this::toRes);
    }

    @Override
    public ProductDtos.Response update(Long id, ProductDtos.Update req) {
        Product p = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("상품이 존재하지 않습니다."));
        if (req.name() != null) p.setName(req.name());
        if (req.price() != null) p.setPrice(req.price());
        if (req.description() != null) p.setDescription(req.description());
        if (req.stock() != null) p.setStock(req.stock());
        if (req.active() != null) p.setActive(req.active());
        return toRes(p);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    private ProductDtos.Response toRes(Product p) {
        return new ProductDtos.Response(p.getId(), p.getName(), p.getPrice(), p.getDescription(), p.getStock(), p.getActive());
    }
}