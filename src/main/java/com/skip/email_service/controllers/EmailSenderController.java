package com.skip.email_service.controllers;


import com.skip.email_service.dto.EmailDTO;
import com.skip.email_service.services.EmailSenderService;
import com.skip.email_service.services.EmailServiceException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@Profile("aws")
@RequestMapping("/api/email")
public class EmailSenderController {

    @Autowired
    private EmailSenderService emailSenderService;

    @PostMapping()
    public ResponseEntity<String> sendEmail(@RequestBody EmailDTO emailDTO){
        try{
            emailSenderService.sendIndividualEmail(emailDTO.from(),emailDTO.to(), emailDTO.subject(), emailDTO.body());
            return ResponseEntity.ok("Email sent successfully");
        }catch(EmailServiceException exception){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error while sending email: "+ exception.getCause());
        }
    }
}
