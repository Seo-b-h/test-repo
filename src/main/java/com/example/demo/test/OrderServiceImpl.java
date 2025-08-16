package com.example.demo.test;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;


@Service
@RequiredArgsConstructor
@Transactional
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepo;
    private final ProductRepository productRepo;

    @Override
    public OrderDtos.Response create(Long memberId, OrderDtos.Create req) {
        Order order = new Order();
        order.setMemberId(memberId);
        order.setStatus(Order.OrderStatus.CREATED);
        List<OrderItem> lines = new ArrayList<>();
        long total = 0L;

        for (OrderDtos.Create.Item i : req.items()) {
            Product p = productRepo.findById(i.productId())
                    .orElseThrow(() -> new IllegalArgumentException("상품이 존재하지 않습니다: " + i.productId()));
            if (p.getStock() < i.quantity()) {
                throw new IllegalStateException("재고 부족: " + p.getName());
            }
            p.setStock(p.getStock() - i.quantity());
            OrderItem oi = OrderItem.builder()
                    .order(order).product(p)
                    .quantity(i.quantity()).unitPrice(p.getPrice())
                    .build();
            lines.add(oi);
            total += p.getPrice() * i.quantity();
        }
        order.setItems(lines);
        order.setTotalPrice(total);
        Order saved = orderRepo.save(order);
        return toRes(saved);
    }

    @Override @Transactional(readOnly = true)
    public OrderDtos.Response get(Long memberId, Long orderId) {
        Order o = orderRepo.findById(orderId)
                .filter(or -> or.getMemberId().equals(memberId))
                .orElseThrow(() -> new IllegalArgumentException("주문이 존재하지 않습니다."));
        return toRes(o);
    }

    @Override @Transactional(readOnly = true)
    public List<OrderDtos.Response> list(Long memberId) {
        return orderRepo.findByMemberIdOrderByIdDesc(memberId).stream().map(this::toRes).toList();
    }

    @Override
    public OrderDtos.Response cancel(Long memberId, Long orderId) {
        Order o = orderRepo.findById(orderId)
                .filter(or -> or.getMemberId().equals(memberId))
                .orElseThrow(() -> new IllegalArgumentException("주문이 존재하지 않습니다."));
        if (o.getStatus() == Order.OrderStatus.CANCELED) return toRes(o);
        // 간단한 재고 롤백
        for (OrderItem line : o.getItems()) {
            Product p = line.getProduct();
            p.setStock(p.getStock() + line.getQuantity());
        }
        o.setStatus(Order.OrderStatus.CANCELED);
        return toRes(o);
    }

    private OrderDtos.Response toRes(Order o) {
        return new OrderDtos.Response(
                o.getId(),
                o.getStatus().name(),
                o.getTotalPrice(),
                o.getItems().stream()
                        .map(li -> new OrderDtos.Response.Line(
                                li.getProduct().getId(),
                                li.getProduct().getName(),
                                li.getQuantity(),
                                li.getUnitPrice()))
                        .toList()
        );
    }
}
