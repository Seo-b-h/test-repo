package com.example.demo.test;

import java.util.List;

public interface CartService {
    List<CartDtos.Item> list(Long memberId);
    CartDtos.Item add(Long memberId, CartDtos.Add req);
    CartDtos.Item updateQuantity(Long memberId, Long cartItemId, CartDtos.UpdateQuantity req);
    void remove(Long memberId, Long cartItemId);
    void clear(Long memberId);
}