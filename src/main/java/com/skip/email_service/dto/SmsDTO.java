package com.skip.email_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record SmsDTO(

        @NotBlank
        @Pattern(
                regexp = "^\\+[1-9]\\d{7,14}$",
                message = "O telefone deve estar no formato internacional, por exemplo: +5511999999999"
        )
        String phoneNumber,

        @NotBlank
        @Size(max = 1600)
        String message

) {}