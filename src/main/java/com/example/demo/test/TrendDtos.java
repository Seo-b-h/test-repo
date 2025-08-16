package com.example.demo.test;


import java.util.List;

public class TrendDtos {
    public record RevenueTrend(int window, double slope, String direction, double growthRatePct,
                               List<ChartDtos.Point> movingAverage) {}
    public record ProductGrowth(Long productId, String productName, double growthRatio) {}
}