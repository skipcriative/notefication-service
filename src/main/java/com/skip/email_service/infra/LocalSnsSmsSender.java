
package com.skip.email_service.infra;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("!aws")
public class LocalSnsSmsSender implements SmsSender {
    @Override
    public void sendSms(String phoneNumber, String message) {

        System.out.println("===== SIMULAÇÃO DE SMS =====");
        System.out.println("Destinatário: " + phoneNumber);
        System.out.println("Mensagem: " + message);
        System.out.println("SMS simulado com sucesso!");
        System.out.println("============================");
    }
}
