package com.manager.api.rechargetestwhatsapp.task.props;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "twilio")
@Getter
@Setter
public class TwilioProps {

    private String accountSid;
    private String authToken;
    private String whatsappFrom;
    private String smsFrom;

    private ExceptionCodes exceptionCodes = new ExceptionCodes();

    @Getter @Setter
    public static class ExceptionCodes {
        private Integer invalidPhoneNumberExceptionCode;
        private Integer invalidPhoneNumberUnsupportedCountry;
    }

}
