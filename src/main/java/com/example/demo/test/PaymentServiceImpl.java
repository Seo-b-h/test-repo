package com.example.demo.test;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepo;
    private final OrderRepository orderRepo;
    private final PaymentProviderClient provider;

    @Override
    public PaymentDtos.Response initiate(PaymentDtos.Create req) {
        Order order = orderRepo.findById(req.orderId())
                .orElseThrow(() -> new IllegalArgumentException("주문이 존재하지 않습니다."));
        if (order.getStatus() == Order.OrderStatus.PAID)
            throw new IllegalStateException("이미 결제된 주문입니다.");

        String tid = provider.authorize(order.getTotalPrice(), req.method());
        Payment p = Payment.builder()
                .order(order)
                .amount(order.getTotalPrice())
                .status(Payment.Status.AUTHORIZED)
                .method(req.method())
                .transactionId(tid)
                .build();
        return toRes(paymentRepo.save(p));
    }

    @Override
    public PaymentDtos.Response capture(Long paymentId) {
        Payment p = paymentRepo.findById(paymentId)
                .orElseThrow(() -> new IllegalArgumentException("결제 내역이 존재하지 않습니다."));
        provider.capture(p.getTransactionId());
        p.setStatus(Payment.Status.CAPTURED);
        p.setApprovedAt(LocalDateTime.now());

        Order o = p.getOrder();
        o.setStatus(Order.OrderStatus.PAID);
        return toRes(p);
    }

    @Override
    public PaymentDtos.Response cancel(Long paymentId) {
        Payment p = paymentRepo.findById(paymentId)
                .orElseThrow(() -> new IllegalArgumentException("결제 내역이 존재하지 않습니다."));
        provider.cancel(p.getTransactionId());
        p.setStatus(Payment.Status.CANCELED);

        // 주문도 취소 처리
        Order o = p.getOrder();
        o.setStatus(Order.OrderStatus.CANCELED);
        return toRes(p);
    }

    @Override @Transactional(readOnly = true)
    public PaymentDtos.Response get(Long paymentId) {
        return paymentRepo.findById(paymentId).map(this::toRes)
                .orElseThrow(() -> new IllegalArgumentException("결제 내역이 존재하지 않습니다."));
    }

    private PaymentDtos.Response toRes(Payment p) {
        return new PaymentDtos.Response(
                p.getId(), p.getOrder().getId(), p.getAmount(),
                p.getStatus().name(), p.getMethod(), p.getTransactionId());
    }
}
