package com.example.demo.test;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TrendServiceImpl implements TrendService {

    private final AnalyticsRepository repo;

    @Override
    public TrendDtos.RevenueTrend revenueTrend(LocalDate from, LocalDate to, int window) {
        LocalDateTime f = from.atStartOfDay();
        LocalDateTime t = to.atTime(23,59,59);

        var daily = repo.revenueByDay(f,t).stream()
                .map(r -> new ChartDtos.Point(((java.sql.Date) r[0]).toLocalDate(), ((Number) r[1]).longValue()))
                .toList();

        var ma = movingAverage(daily, Math.max(1, window));
        double slope = linearSlope(ma);
        String dir = slope > 0 ? "UP" : (slope < 0 ? "DOWN" : "FLAT");
        double growth = growthRatePct(ma);

        return new TrendDtos.RevenueTrend(window, slope, dir, growth, ma);
    }

    @Override
    public List<TrendDtos.ProductGrowth> productGrowth(LocalDate from, LocalDate to, int limit) {
        // 최근 기간 vs 직전 동일 기간 매출 비율
        LocalDate mid = from.plusDays((to.toEpochDay() - from.toEpochDay()) / 2);
        var first = repo.topProducts(from.atStartOfDay(), mid.atTime(23,59,59));
        var second = repo.topProducts(mid.plusDays(1).atStartOfDay(), to.atTime(23,59,59));

        record Row(Long id, String name, long amount) {}
        var before = first.stream().map(r -> new Row(((Number) r[0]).longValue(), (String) r[1], ((Number) r[3]).longValue())).toList();
        var after  = second.stream().map(r -> new Row(((Number) r[0]).longValue(), (String) r[1], ((Number) r[3]).longValue())).toList();

        var out = new ArrayList<TrendDtos.ProductGrowth>();
        for (Row a : after) {
            long prev = before.stream().filter(b -> b.id.equals(a.id)).map(b -> b.amount).findFirst().orElse(0L);
            double ratio = prev == 0 ? (a.amount > 0 ? Double.POSITIVE_INFINITY : 0.0) : (double) a.amount / prev;
            out.add(new TrendDtos.ProductGrowth(a.id, a.name, ratio));
        }
        out.sort(Comparator.comparingDouble(TrendDtos.ProductGrowth::growthRatio).reversed());
        return out.stream().limit(limit).toList();
    }

    private List<ChartDtos.Point> movingAverage(List<ChartDtos.Point> src, int w) {
        if (w <= 1) return src;
        var list = new ArrayList<ChartDtos.Point>();
        long sum = 0;
        for (int i = 0; i < src.size(); i++) {
            sum += src.get(i).value();
            if (i >= w) sum -= src.get(i - w).value();
            long avg = i >= w - 1 ? Math.round((double) sum / w) : src.get(i).value();
            list.add(new ChartDtos.Point(src.get(i).date(), avg));
        }
        return list;
    }

    private double linearSlope(List<ChartDtos.Point> pts) {
        int n = pts.size();
        if (n < 2) return 0;
        double sx=0, sy=0, sxx=0, sxy=0;
        for (int i=0;i<n;i++) {
            double x=i, y=pts.get(i).value();
            sx+=x; sy+=y; sxx+=x*x; sxy+=x*y;
        }
        return (n*sxy - sx*sy) / (n*sxx - sx*sx + 1e-9);
        // 단순선형회귀 기울기
    }

    private double growthRatePct(List<ChartDtos.Point> pts) {
        if (pts.size() < 2) return 0;
        double first = pts.get(0).value();
        double last  = pts.get(pts.size()-1).value();
        if (first <= 0) return last>0 ? 100.0 : 0.0;
        return (last - first) * 100.0 / first;
    }
}
