package com.manager.api.rechargetestwhatsapp.task.service;

import com.manager.api.rechargetestwhatsapp.task.entity.Transaction;
import com.manager.api.rechargetestwhatsapp.task.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl {

    private final TransactionRepository transactionRepository;

    public void saveTransaction(Map<String, Object> payload) {
        try {
            Transaction tx = Transaction.builder()
                    .transactionId((String) payload.get("transactionId"))
                    .customerId((String) payload.get("customerId"))
                    .subscriptionId((String) payload.get("subscriptionId"))
                    .planId((String) payload.get("planId"))
                    .amount(new BigDecimal(String.valueOf(payload.get("amount"))))
                    .currency((String) payload.get("currency"))
                    .status((String) payload.get("status"))
                    .recurring((Boolean) payload.get("recurring"))
                    .is99((Boolean) payload.get("is99"))
                    .createdAt(Instant.now())
                    .build();

            transactionRepository.save(tx);
        } catch (Exception e) {
            System.out.println("Ошибка при сохранении транзакции: " + e.getMessage());
        }
    }
}
