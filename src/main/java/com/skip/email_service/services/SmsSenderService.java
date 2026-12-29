package com.skip.email_service.services;

import com.skip.email_service.infra.SmsSender;
import com.skip.email_service.infra.SnsSmsSender;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
public class SmsSenderService {

    @Autowired
    private SmsSender snsSmsSender;
    public void sendSms(String phoneNumber, String message) {
        snsSmsSender.sendSms(phoneNumber, message);
    }
}