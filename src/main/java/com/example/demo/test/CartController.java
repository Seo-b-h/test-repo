package com.example.demo.test;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {
    private final CartService service;
    public CartController(CartService service) { this.service = service; }

    // 실제 서비스에서는 SecurityContext에서 memberId 추출
    private Long mockMemberId() { return 1L; }

    @GetMapping
    public ApiResponse<List<CartDtos.Item>> list() {
        return ApiResponse.ok(service.list(mockMemberId()));
    }

    @PostMapping
    public ApiResponse<CartDtos.Item> add(@RequestBody CartDtos.Add req) {
        return ApiResponse.ok(service.add(mockMemberId(), req));
    }

    @PatchMapping("/{cartItemId}")
    public ApiResponse<CartDtos.Item> update(@PathVariable Long cartItemId, @RequestBody CartDtos.UpdateQuantity req) {
        return ApiResponse.ok(service.updateQuantity(mockMemberId(), cartItemId, req));
    }

    @DeleteMapping("/{cartItemId}")
    public ApiResponse<Void> remove(@PathVariable Long cartItemId) {
        service.remove(mockMemberId(), cartItemId);
        return ApiResponse.ok(null);
    }

    @DeleteMapping
    public ApiResponse<Void> clear() {
        service.clear(mockMemberId());
        return ApiResponse.ok(null);
    }
}