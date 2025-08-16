package com.example.demo.test;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AnalyticsServiceImpl implements AnalyticsService {

    private final AnalyticsRepository repo;

    @Override
    public ChartDtos.Series revenueByDay(LocalDate from, LocalDate to) {
        LocalDateTime f = from.atStartOfDay();
        LocalDateTime t = to.atTime(23,59,59);
        var points = repo.revenueByDay(f,t).stream()
                .map(r -> new ChartDtos.Point(((java.sql.Date) r[0]).toLocalDate(), ((Number) r[1]).longValue()))
                .toList();
        return new ChartDtos.Series("revenue", points);
    }

    @Override
    public ChartDtos.Series ordersByDay(LocalDate from, LocalDate to) {
        LocalDateTime f = from.atStartOfDay();
        LocalDateTime t = to.atTime(23,59,59);
        var points = repo.ordersByDay(f,t).stream()
                .map(r -> new ChartDtos.Point(((java.sql.Date) r[0]).toLocalDate(), ((Number) r[1]).longValue()))
                .toList();
        return new ChartDtos.Series("orders", points);
    }

    @Override
    public List<TopProduct> topProducts(LocalDate from, LocalDate to, int limit) {
        LocalDateTime f = from.atStartOfDay();
        LocalDateTime t = to.atTime(23,59,59);
        return repo.topProducts(f,t).stream()
                .map(r -> new TopProduct(
                        ((Number) r[0]).longValue(), (String) r[1],
                        ((Number) r[2]).longValue(), ((Number) r[3]).longValue()))
                .limit(limit)
                .toList();
    }
}