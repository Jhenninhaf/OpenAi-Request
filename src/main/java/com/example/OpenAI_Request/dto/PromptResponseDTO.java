package com.example.OpenAI_Request.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class PromptResponseDTO {

    private Long id;
    private String prompt;
    private String gptResponseJson;
}
