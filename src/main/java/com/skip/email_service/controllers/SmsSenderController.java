package com.skip.email_service.controllers;

import com.skip.email_service.dto.SmsDTO;
import com.skip.email_service.services.SmsSenderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sms")
public class SmsSenderController {

    @Autowired
    private SmsSenderService smsSenderService;

    @PostMapping
    public ResponseEntity<String> sendSms(@Valid @RequestBody SmsDTO smsDTO) {

        try {
            smsSenderService.sendSms(
                    smsDTO.phoneNumber(),
                    smsDTO.message()
            );

            return ResponseEntity.ok("SMS enviado com sucesso");

        } catch (Exception exception) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro ao enviar SMS: " + exception.getMessage());
        }
    }
}