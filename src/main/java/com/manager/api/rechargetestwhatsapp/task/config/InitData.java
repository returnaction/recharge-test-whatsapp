package com.manager.api.rechargetestwhatsapp.task.config;

import com.manager.api.rechargetestwhatsapp.task.entity.SmsCodeInfo;
import com.manager.api.rechargetestwhatsapp.task.repository.WhatsAppRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
@RequiredArgsConstructor
public class InitData implements CommandLineRunner {
    private final WhatsAppRepository whatsAppRepository;
    @Override
    public void run(String... args) throws Exception {
        SmsCodeInfo code = SmsCodeInfo.builder()
                .toUserPhone("+1234567890")
                .generatedPassword("123456")
                .createdAt(new Date())
                .build();

        whatsAppRepository.save(code);
        System.out.println("Test SMS code saved: " + code);
    }
}
