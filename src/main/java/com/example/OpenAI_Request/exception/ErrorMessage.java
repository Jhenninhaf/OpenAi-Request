package com.example.OpenAI_Request.exception;

import java.time.LocalDateTime;

public record ErrorMessage(
        int status,
        LocalDateTime timestamp,
        String message,
        String description
) {}