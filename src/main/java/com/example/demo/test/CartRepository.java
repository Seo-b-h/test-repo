package com.example.demo.test;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByMemberId(Long memberId);
    Optional<CartItem> findByMemberIdAndProduct_Id(Long memberId, Long productId);
    void deleteByMemberId(Long memberId);
}