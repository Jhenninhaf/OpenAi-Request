package com.example.OpenAI_Request.service;

import com.example.OpenAI_Request.client.GptClient;
import com.example.OpenAI_Request.domain.PromptEntity;
import com.example.OpenAI_Request.dto.AskRequest;
import com.example.OpenAI_Request.dto.AskResponse;
import com.example.OpenAI_Request.exception.ResourceNotFoundException;
import com.example.OpenAI_Request.repository.PromptRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class AskService {

    private final GptClient gptClient;
    private final PromptRepository repository;

    private static final String SYSTEM_PROMPT =
            "Answer with ONLY the final exact value. No explanation. No text. No formatting. Examples: 3, 4, true, false.";

    public AskResponse createPromptAndPersistGptResponse(AskRequest dto) {
        String gptResponseContent =
                gptClient.requestChatCompletionContent(SYSTEM_PROMPT, dto.getPrompt());

        PromptEntity entityToSave = PromptEntity.builder()
                .prompt(dto.getPrompt())
                .gptResponseJson(gptResponseContent)
                .createdAt(LocalDateTime.now())
                .build();

        PromptEntity savedEntity = repository.save(entityToSave);

        return AskResponse.builder()
                .id(savedEntity.getId())
                .prompt(savedEntity.getPrompt())
                .gptResponseJson(savedEntity.getGptResponseJson())
                .build();
    }

    public List<AskResponse> listAllPrompts() {
        return repository.findAll()
                .stream()
                .map(entity -> AskResponse.builder()
                        .id(entity.getId())
                        .prompt(entity.getPrompt())
                        .gptResponseJson(entity.getGptResponseJson())
                        .build())
                .toList();
    }

    public AskResponse getPromptById(Long id) {
        PromptEntity entity = repository.findById(id)
                .orElseThrow(() -> new
                        ResourceNotFoundException("Prompt não encontrado com o ID: " + id));

        return AskResponse.builder()
                .id(entity.getId())
                .prompt(entity.getPrompt())
                .gptResponseJson(entity.getGptResponseJson())
                .build();
    }



}
