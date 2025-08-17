package com.manager.api.rechargetestwhatsapp.task.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.ToString;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Document("sms_codes")
@Getter
@Builder
@AllArgsConstructor
@ToString
public class SmsCodeInfo {
    @Id
    private String id;
    private String toUserPhone;
    private String generatedPassword;
    private Date createdAt;
}
