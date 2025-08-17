package com.manager.api.rechargetestwhatsapp.task.service;

import com.manager.api.rechargetestwhatsapp.task.entity.SmsCodeInfo;
import com.manager.api.rechargetestwhatsapp.task.repository.WhatsAppRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
@RequiredArgsConstructor
public class FakeSmsServiceImpl  implements WhatsAppService {

    private final WhatsAppRepository whatsAppRepository;

    @Override
    public String smsSender(String toUserPhone) {
        String code = ServiceGeneratePassword.generateRandomPassword();

        whatsAppRepository.save(SmsCodeInfo.builder()
                .toUserPhone(toUserPhone)
                .generatedPassword(code)
                .createdAt(new Date())
                .build());

        System.out.println("FAKE_SMS: sending code " + code + " to " + toUserPhone);
        return "FAKE_SMS: Password sent to " + toUserPhone;
    }
}
