package com.skip.email_service.infra;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.sns.SnsClient;
import software.amazon.awssdk.services.sns.model.PublishRequest;
import software.amazon.awssdk.services.sns.model.PublishResponse;

@Service
@Profile("aws")
public class SnsSmsSender implements SmsSender {
    @Autowired
    private SnsClient snsClient;

    @Override
    public void sendSms(String phoneNumber, String message) {

        PublishRequest request = PublishRequest.builder()
                .phoneNumber(phoneNumber)
                .message(message)
                .build();

        PublishResponse response = snsClient.publish(request);

        System.out.println("SMS enviado. Message ID: " + response.messageId());
    }
}