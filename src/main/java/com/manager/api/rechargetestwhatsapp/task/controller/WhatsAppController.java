package com.manager.api.rechargetestwhatsapp.task.controller;

import com.manager.api.rechargetestwhatsapp.task.service.WhatsAppService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth/sms-controller")
public class WhatsAppController {

    //@Qualifier("fakeSmsServiceImpl") //TODO для тестов использовал вот это
    private final WhatsAppService serviceSenderSms;

    @PostMapping("/send-sms/{userphone}")
    public ResponseEntity<String> sendSms(@PathVariable String userphone) {
        String sender = serviceSenderSms.smsSender(userphone);
        return new ResponseEntity<>(sender, HttpStatus.OK);
    }
}