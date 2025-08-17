package com.manager.api.rechargetestwhatsapp.task.controller;

import com.manager.api.rechargetestwhatsapp.task.service.AnalyticsServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/analytics/stats")
public class AnalyticsStatsController {

    private final AnalyticsServiceImpl analyticsService;

    @GetMapping("/events/total")
    public ResponseEntity<?> totalEvents() {
        return ResponseEntity.ok(analyticsService.getTotalEvents());
    }

    @GetMapping("/transactions/total")
    public ResponseEntity<?> totalTransactions() {
        return ResponseEntity.ok(analyticsService.getTotalRevenue());
    }

    @GetMapping("/transactions/count")
    public ResponseEntity<?> countTransactions() {
        return ResponseEntity.ok(analyticsService.getTransactionCount());
    }
}
