package com.skip.email_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public record EmailDTO(
        @NotEmpty @Email String from,
        @NotEmpty List<@Email String> to,
        @NotEmpty String subject,
        @NotEmpty String body
) {}
