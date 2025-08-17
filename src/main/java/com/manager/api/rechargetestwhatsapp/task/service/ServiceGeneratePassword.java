package com.manager.api.rechargetestwhatsapp.task.service;

import java.security.SecureRandom;

public class ServiceGeneratePassword {

    public static String generateRandomPassword() {
        SecureRandom random = new SecureRandom();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }
}