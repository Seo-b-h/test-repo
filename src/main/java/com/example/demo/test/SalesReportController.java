package com.example.demo.test;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports/sales")
public class SalesReportController {

    private final SalesReportService service;
    public SalesReportController(SalesReportService service) { this.service = service; }

    @PostMapping
    public ApiResponse<SalesReportDtos.Summary> create(@RequestBody SalesReportDtos.Request req) {
        return ApiResponse.ok(service.build(req));
    }
}