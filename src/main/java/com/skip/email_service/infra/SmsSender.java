
package com.skip.email_service.infra;

public interface SmsSender {

    void sendSms(String phoneNumber, String message);

}
