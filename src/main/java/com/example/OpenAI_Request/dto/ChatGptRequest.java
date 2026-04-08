package com.example.OpenAI_Request.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ChatGptRequest {
    @NotBlank
    private String prompt;
}