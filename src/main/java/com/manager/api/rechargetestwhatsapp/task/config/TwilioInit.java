package com.manager.api.rechargetestwhatsapp.task.config;

import com.manager.api.rechargetestwhatsapp.task.props.TwilioProps;
import com.twilio.Twilio;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TwilioInit {

    private final TwilioProps twilioProps;

    @PostConstruct
    void init(){
        Twilio.init(twilioProps.getAccountSid(), twilioProps.getAuthToken());
    }
}
