package com.example.demo.test;

import java.time.LocalDate;
import java.util.List;

public class ChartDtos {
    public record Point(LocalDate date, long value) {}
    public record Series(String name, List<Point> points) {}
}