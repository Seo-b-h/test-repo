package com.example.demo.test;

public interface SalesReportService {
    SalesReportDtos.Summary build(SalesReportDtos.Request req);
}