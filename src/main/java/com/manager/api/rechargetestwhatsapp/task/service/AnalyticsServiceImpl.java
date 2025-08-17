package com.manager.api.rechargetestwhatsapp.task.service;

import com.manager.api.rechargetestwhatsapp.task.repository.EventRepository;
import com.manager.api.rechargetestwhatsapp.task.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AnalyticsServiceImpl {
    private final EventRepository eventRepository;
    private final TransactionRepository transactionRepository;

    public Map<String, Object> getTotalEvents() {
        long count = eventRepository.count();
        return Map.of("totalEvents", count);
    }

    public Map<String, Object> getTotalRevenue() {
        var all = transactionRepository.findAll();
        BigDecimal total = all.stream()
                .map(tx -> tx.getAmount() != null ? tx.getAmount() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return Map.of("totalRevenue", total);
    }

    public Map<String, Object> getTransactionCount() {
        long count = transactionRepository.count();
        return Map.of("transactionCount", count);
    }
}
