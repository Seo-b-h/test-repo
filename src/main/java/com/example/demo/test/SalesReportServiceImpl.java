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
public class SalesReportServiceImpl implements SalesReportService {

    private final SalesReportRepository repo;

    @Override
    public SalesReportDtos.Summary build(SalesReportDtos.Request req) {
        LocalDate fromDate = req.from() != null ? req.from() : LocalDate.now().minusDays(7);
        LocalDate toDate = req.to() != null ? req.to() : LocalDate.now();
        LocalDateTime from = fromDate.atStartOfDay();
        LocalDateTime to = toDate.atTime(23,59,59);

        Object[] agg = repo.aggregate(from, to);
        long orderCount = ((Number) agg[0]).longValue();
        long revenue = ((Number) agg[1]).longValue();

        List<SalesReportDtos.TopItem> top = repo.topItems(from, to).stream()
                .map(r -> new SalesReportDtos.TopItem(
                        ((Number) r[0]).longValue(),
                        (String) r[1],
                        ((Number) r[2]).longValue(),
                        ((Number) r[3]).longValue()
                )).limit(10).toList();

        return new SalesReportDtos.Summary(fromDate, toDate, orderCount, revenue, top);
    }
}