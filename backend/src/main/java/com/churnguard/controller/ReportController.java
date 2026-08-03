package com.churnguard.controller;

import com.churnguard.dto.response.RevenueReportResponse;
import com.churnguard.service.ReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.churnguard.dto.response.TopCustomerResponse;
import java.util.List;

import com.churnguard.dto.response.ExpiringSubscriptionResponse;

import com.churnguard.dto.response.ExpiredSubscriptionResponse;
import com.churnguard.dto.response.SubscriptionStatusReportResponse;


@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/monthly-revenue")
    public ResponseEntity<RevenueReportResponse> getRevenueReport() {

        return ResponseEntity.ok(
                reportService.getRevenueReport());
    }

    @GetMapping("/top-customers")
public ResponseEntity<List<TopCustomerResponse>> getTopCustomers() {

    return ResponseEntity.ok(
            reportService.getTopCustomers());
}

@GetMapping("/expiring-soon")
public ResponseEntity<List<ExpiringSubscriptionResponse>> getExpiringSubscriptions() {

    return ResponseEntity.ok(
            reportService.getExpiringSubscriptions());
}

@GetMapping("/expired")
public ResponseEntity<List<ExpiredSubscriptionResponse>> getExpiredSubscriptions() {

    return ResponseEntity.ok(
            reportService.getExpiredSubscriptions());
}

@GetMapping("/subscription-status")
public ResponseEntity<SubscriptionStatusReportResponse>
getSubscriptionStatusReport() {

    return ResponseEntity.ok(
            reportService.getSubscriptionStatusReport());
}
}