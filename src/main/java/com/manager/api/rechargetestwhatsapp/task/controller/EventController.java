package com.manager.api.rechargetestwhatsapp.task.controller;

import com.manager.api.rechargetestwhatsapp.task.service.EventServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/analytics")
public class EventController {

    // принмаем любые ивенты
    //    session_start, app_foreground, first_open
    //      qr_scanned, powerbank_rented


    private final EventServiceImpl eventService;

    @PostMapping("/event")
    public ResponseEntity<?> ingestEvent(@RequestBody Map<String, Object> payload) {
        try {
            eventService.saveEvent(payload);
            return ResponseEntity.ok("ok");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
