package com.example.demo.test;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CartServiceImpl implements CartService {
    private final CartRepository cartRepo;
    private final ProductRepository productRepo;

    @Override @Transactional(readOnly = true)
    public List<CartDtos.Item> list(Long memberId) {
        return cartRepo.findByMemberId(memberId).stream().map(this::toItem).toList();
    }

    @Override
    public CartDtos.Item add(Long memberId, CartDtos.Add req) {
        Product product = productRepo.findById(req.productId())
                .orElseThrow(() -> new IllegalArgumentException("상품이 존재하지 않습니다."));
        CartItem item = cartRepo.findByMemberIdAndProduct_Id(memberId, req.productId())
                .map(ci -> { ci.setQuantity(ci.getQuantity() + req.quantity()); return ci; })
                .orElse(CartItem.builder().memberId(memberId).product(product).quantity(req.quantity()).build());
        return toItem(cartRepo.save(item));
    }

    @Override
    public CartDtos.Item updateQuantity(Long memberId, Long cartItemId, CartDtos.UpdateQuantity req) {
        CartItem item = cartRepo.findById(cartItemId)
                .filter(ci -> ci.getMemberId().equals(memberId))
                .orElseThrow(() -> new IllegalArgumentException("장바구니 항목이 존재하지 않습니다."));
        item.setQuantity(req.quantity());
        return toItem(item);
    }

    @Override
    public void remove(Long memberId, Long cartItemId) {
        CartItem item = cartRepo.findById(cartItemId)
                .filter(ci -> ci.getMemberId().equals(memberId))
                .orElseThrow(() -> new IllegalArgumentException("장바구니 항목이 존재하지 않습니다."));
        cartRepo.delete(item);
    }

    @Override
    public void clear(Long memberId) {
        cartRepo.deleteByMemberId(memberId);
    }

    private CartDtos.Item toItem(CartItem ci) {
        return new CartDtos.Item(ci.getId(), ci.getProduct().getId(), ci.getProduct().getName(),
                ci.getProduct().getPrice(), ci.getQuantity());
    }
}