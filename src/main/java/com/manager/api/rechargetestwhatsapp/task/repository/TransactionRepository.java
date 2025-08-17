package com.manager.api.rechargetestwhatsapp.task.repository;

import com.manager.api.rechargetestwhatsapp.task.entity.Transaction;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TransactionRepository extends MongoRepository<Transaction, String> {
}
