package com.manager.api.rechargetestwhatsapp.task.repository;

import com.manager.api.rechargetestwhatsapp.task.entity.Event;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EventRepository extends MongoRepository<Event, String> {
}
