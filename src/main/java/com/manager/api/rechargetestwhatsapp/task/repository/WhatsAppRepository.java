package com.manager.api.rechargetestwhatsapp.task.repository;

import com.manager.api.rechargetestwhatsapp.task.entity.SmsCodeInfo;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface WhatsAppRepository extends MongoRepository<SmsCodeInfo, String> {

}
