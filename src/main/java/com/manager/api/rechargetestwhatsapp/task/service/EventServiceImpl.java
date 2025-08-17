package com.manager.api.rechargetestwhatsapp.task.service;

import com.manager.api.rechargetestwhatsapp.task.entity.Event;
import com.manager.api.rechargetestwhatsapp.task.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class EventServiceImpl {
    private final EventRepository eventRepository;

    public void saveEvent(Map<String, Object> payload) {
        try {
            String eventName = (String) payload.get("eventName");
            if (eventName == null || eventName.isBlank()) {
                System.out.println("eventName is required");
                return;
            }

            Event doc = Event.builder()
                    .eventName(eventName)
                    .userId((String) payload.get("userId"))
                    .os((String) payload.get("os"))
                    .region((String) payload.get("region"))
                    .eventTime(Instant.now())
                    .params((Map<String, Object>) payload.get("params"))
                    .build();

            eventRepository.save(doc);
        } catch (Exception e) {
            System.out.println("Ошибка при сохранении ивента: " + e.getMessage());
        }
    }
}
