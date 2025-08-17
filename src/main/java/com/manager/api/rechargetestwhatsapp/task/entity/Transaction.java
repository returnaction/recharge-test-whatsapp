package com.manager.api.rechargetestwhatsapp.task.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.Instant;

@Document("transactions")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Transaction {

    @Id
    private String id;

    private String transactionId;
    private String customerId;
    private String subscriptionId;
    private String planId;

    private BigDecimal amount;
    private String currency;       //TODO  добавть разные валюты
    private String status;         //TODO вынесте в enum
    private Boolean recurring;
    private Boolean is99;

    private Instant createdAt;
}
