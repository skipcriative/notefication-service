package com.skip.email_service.services;

import com.skip.email_service.infra.SesEmailSender;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Profile("aws")
public class EmailSenderService {

    @Autowired
    private SesEmailSender sesEmailSender;

    public void sendIndividualEmail(String from, List<String> recipients, String subject, String body){
        for(String recipient: recipients) {
            sesEmailSender.sendEmail(from, recipient, subject, body);
        }
    }
}
