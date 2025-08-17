package com.manager.api.rechargetestwhatsapp.task.service;

import com.manager.api.rechargetestwhatsapp.task.entity.SmsCodeInfo;
import com.manager.api.rechargetestwhatsapp.task.exception.RechargeApiException;
import com.manager.api.rechargetestwhatsapp.task.props.TwilioProps;
import com.manager.api.rechargetestwhatsapp.task.repository.WhatsAppRepository;
import com.twilio.exception.ApiException;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Objects;

// TODO выключал для тестирования использую FakeSmsService
@Service
@RequiredArgsConstructor
@Primary
public class WhatsAppServiceImpl implements WhatsAppService {

    private final WhatsAppRepository whatsAppRepository;
    private final TwilioProps twilioProps;

    @Override
    public String smsSender(String toUserPhone) {
        if (toUserPhone == null || !toUserPhone.matches("^\\+\\d{6,15}$")) {
            throw new RechargeApiException(HttpStatus.BAD_REQUEST, "Unable to send SMS due to an invalid phone number");
        }

        String code = ServiceGeneratePassword.generateRandomPassword();

        try {
            Message message = Message.creator(
                    new PhoneNumber("whatsapp:" + toUserPhone),
                    new PhoneNumber(twilioProps.getWhatsappFrom()),
                    "Your login code: " + code
            ).create();

            whatsAppRepository.save(SmsCodeInfo.builder()
                    .toUserPhone(toUserPhone)
                    .generatedPassword(code)
                    .createdAt(new Date())
                    .build());

            System.out.println("Code sent. phone=" + toUserPhone);
            return "Code sent";
        } catch (ApiException e) {
            //TODO коды для ошибок может сделать отдельным ConfProp файлом но уже не стал заморачиваться а кинул их в Twillio Prop
            Integer invalidCode = twilioProps.getExceptionCodes().getInvalidPhoneNumberExceptionCode();
            Integer unsupportedCode = twilioProps.getExceptionCodes().getInvalidPhoneNumberUnsupportedCountry();

            if (invalidCode != null && Objects.equals(e.getCode(), invalidCode)) {
                throw new RechargeApiException(HttpStatus.BAD_REQUEST, "Unable to send code: invalid phone number");
            } else if (unsupportedCode != null && Objects.equals(e.getCode(), unsupportedCode)) {
                throw new RechargeApiException(HttpStatus.BAD_REQUEST, "WhatsApp is not supported for this country yet");
            } else {
                throw new RechargeApiException(HttpStatus.INTERNAL_SERVER_ERROR, "Failed to send code via WhatsApp");
            }
        } catch (Exception e) {
            throw new RechargeApiException(HttpStatus.INTERNAL_SERVER_ERROR, "Unexpected error while sending code");
        }
    }
}


